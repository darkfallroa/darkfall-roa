package dfhost.cluster;

import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import dfhost.frontend.Guid;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;


public final class AirControlFrame {
    public static final int TYPE=0x7F07;
    private static String name(int id){
        switch(id){case 23555:return "ijo";case 23556:return "hpk";case 16385:return "ive";case 16386:return "cyp";default:return null;}
    }
    public static boolean handles(Object message){return message instanceof SFMessageBase && name(((SFMessageBase)message).caC())!=null;}
    public static boolean permitted(int peer,long source,long target,int own){
        int src=Guid.node(source),dst=Guid.node(target);
        return peer==src && dst==own && ((src>=300&&src<400&&dst>=400&&dst<500)||(src>=400&&src<500&&dst>=300&&dst<400));
    }
    public static byte[] encode(Object value)throws Exception{
        SFMessageBase message=(SFMessageBase)value;int id=message.caC();String expected=name(id);
        if(expected==null || !value.getClass().getName().equals(expected))throw new IllegalArgumentException("Not an audited air control");
        boolean state=id==16385||id==16386;
        ByteBuffer out=ByteBuffer.allocate(state?9:5).order(ByteOrder.LITTLE_ENDIAN);
        out.putInt(id).put((byte)(message.jse?1:0));
        if(state)out.putInt(value.getClass().getField("bsq").getInt(value));
        return out.array();
    }
    public static SFMessageBase decode(byte[] bytes,long source,long target,int peer,int own)throws Exception{
        if(!permitted(peer,source,target,own)||bytes==null||(bytes.length!=5&&bytes.length!=9))throw new IllegalArgumentException("Invalid server air-control envelope");
        ByteBuffer in=ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);int id=in.getInt(),reliable=in.get()&255;String type=name(id);
        boolean state=id==16385||id==16386;
        if(type==null || reliable>1 || bytes.length!=(state?9:5))throw new IllegalArgumentException("Invalid air-control payload");
        Constructor<?> ctor=Class.forName(type).getDeclaredConstructor();ctor.setAccessible(true);
        SFMessageBase message=(SFMessageBase)ctor.newInstance();message.l(new SFGUID(source));message.hD(new SFGUID(target));message.jse=reliable==1;
        if(state)message.getClass().getField("bsq").setInt(message,in.getInt());
        return message;
    }
    private AirControlFrame(){}
}
