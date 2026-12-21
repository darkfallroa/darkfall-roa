package dfhost.proxy;

import dfhost.appearance.PremiumSkins;
import dfhost.frontend.Guid;
import java.lang.reflect.Array;
import java.util.*;


public final class Roa64SkinFeed {
    public static final class Update {
        public final long source,destination;
        public final byte[] payload;
        private Update(long source,long destination,byte[] payload){this.source=source;this.destination=destination;this.payload=payload;}
    }
    private static final class Observer {
        final long actor,destination;
        Observer(long actor,long destination){this.actor=actor;this.destination=destination;}
        @Override public boolean equals(Object value){if(!(value instanceof Observer))return false;Observer o=(Observer)value;return actor==o.actor&&destination==o.destination;}
        @Override public int hashCode(){return Long.valueOf(actor).hashCode()*31+Long.valueOf(destination).hashCode();}
    }
    private static final class Actor {long guid,source,destination;int type;final Map<String,byte[]> items=new LinkedHashMap<String,byte[]>();String signature="";}
    private final Map<Observer,Actor> actors=new LinkedHashMap<Observer,Actor>();
    private static Object get(ProxyCodec c,Object o,String name)throws Exception{for(ProxyTable.WireField f:c.classOf(o).payload())if(f.name.equals(name))return f.field().get(o);throw new ProxyCodecException("Missing appearance field "+name);}
    private static void set(ProxyCodec c,Object o,String name,Object v)throws Exception{for(ProxyTable.WireField f:c.classOf(o).payload())if(f.name.equals(name)){f.field().set(o,v);return;}throw new ProxyCodecException("Missing appearance field "+name);}
    public void observe(ProxyCodec c,Object message,long source,long destination)throws Exception{
        long guid=c.table().guidValue(get(c,message,"bT"));int character=Guid.os(guid);
        if(character<50000||character>=0x100000)return;
        Observer observer=new Observer(guid,destination);
        int flags=((Number)get(c,message,"aGI")).intValue();
        if((flags&2)!=0&&(flags&1)==0){actors.remove(observer);return;}
        Object props=get(c,message,"Li");if(props==null)return;
        Actor a=actors.get(observer);
        for(int i=0;i<Array.getLength(props);i++){
            Object prop=Array.get(props,i);if(prop==null)continue;int id=c.classOf(prop).id;
            if(id!=790&&id!=792)continue;
            Object item=get(c,prop,id==790?"exb":"Ub");if(item==null)continue;
            if(a==null){a=new Actor();a.guid=guid;a.destination=destination;a.type=((Number)get(c,message,"ObjectType")).intValue();a.signature=signature(character);actors.put(observer,a);}


            a.source=source;
            String key=id+":"+c.table().guidValue(get(c,item,"GUID"));
            int op=((Number)get(c,prop,"aGI")).intValue();
            if((op&4)!=0)a.items.remove(key);
            else a.items.put(key,c.encodeNested(prop));
        }
        while(actors.size()>256)actors.remove(actors.keySet().iterator().next());
    }
    private static String signature(int character){return PremiumSkins.instance().active(character).toString();}
    public List<Update> pending(ProxyCodec c)throws Exception{
        List<Update> result=new ArrayList<Update>();
        for(Actor a:actors.values()){
            int character=Guid.os(a.guid);String next=signature(character);if(next.equals(a.signature))continue;
            if(a.items.isEmpty()){a.signature=next;continue;}
            ProxyCodec.Sink out=new ProxyCodec.Sink(256);out.u8(0);out.i32(4);
            byte[] guid=c.encodeNested(c.table().newGuid(a.guid));out.bytes(guid,0,guid.length);out.i32(a.type);out.u16(a.items.size());
            for(byte[] bytes:a.items.values()){
                Object update=c.decodeNested(bytes);


                set(c,update,"aGI",Integer.valueOf(1));
                byte[] data=Roa64State.property(c,update,a.guid);out.bytes(data,0,data.length);
            }
            result.add(new Update(a.source,a.destination,out.toByteArray()));a.signature=next;
        }
        return result;
    }
}
