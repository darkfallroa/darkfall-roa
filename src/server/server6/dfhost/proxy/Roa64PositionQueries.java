package dfhost.proxy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


public final class Roa64PositionQueries {
    private static final int LIMIT = 128;
    private static final long TTL = 30000;
    private final List<Pending> pending = new ArrayList<Pending>();
    private int nextTag = 1;
    private static final class Pending {
        final long src, dst, created;
        final int tag;
        final boolean server;
        Pending(long src,long dst,int tag,boolean server,long now) {
            this.src=src;this.dst=dst;this.tag=tag;this.server=server;this.created=now;
        }
    }

    private void expire(long now) {
        for (Iterator<Pending> it=pending.iterator();it.hasNext();)
            if (now-it.next().created >= TTL) it.remove();
    }

    private void add(long src,long dst,int tag,boolean server,long now) throws ProxyCodecException {
        expire(now);
        if(pending.size()>=LIMIT)throw new ProxyCodecException("Too many outstanding position queries");
        if (!server) for (Pending p : pending)
            if (!p.server && p.src==src && p.dst==dst)
                throw new ProxyCodecException("Overlapping tagless legacy position query refused");
        pending.add(new Pending(src,dst,tag,server,now));
    }

    private int take(long src,long dst,int tag,boolean server,long now) throws ProxyCodecException {
        expire(now);
        for(Iterator<Pending> it=pending.iterator();it.hasNext();) {
            Pending p=it.next();
            if(p.server==server && p.src==dst && p.dst==src && (!server||p.tag==tag)) {
                it.remove();return p.tag;
            }
        }
        throw new ProxyCodecException("Unmatched or expired position-query reply");
    }

    private static byte[] append(byte[] input,int tag) {
        byte[] output=Arrays.copyOf(input,input.length+4);
        for(int i=0;i<4;i++)output[input.length+i]=(byte)(tag >>> (8*i));
        return output;
    }

    private static int tag(byte[] input) throws ProxyCodecException {
        if(input.length<5)throw new ProxyCodecException("Truncated position query");
        ProxyCodec.Source source=new ProxyCodec.Source(input,input.length-4,4);
        return source.i32();
    }

    private static byte[] strip(ProxyCodec codec,int id,byte[] input,long src,long dst) throws ProxyCodecException {
        tag(input);
        if((input[0]&255)>1)throw new ProxyCodecException("Invalid position reliable flag");
        byte[] result=Arrays.copyOf(input,input.length-4);
        codec.decode(id,result,new long[]{src,dst});
        return result;
    }

    public synchronized byte[] fromClient(ProxyCodec codec,int id,byte[] input,long src,long dst,long now) throws ProxyCodecException {
        byte[] legacy=strip(codec,id,input,src,dst);
        int correlation=tag(input);
        if(id==1374)add(src,dst,correlation,false,now);
        else if(id==1375)take(src,dst,correlation,true,now);
        else throw new ProxyCodecException("Not a position query");
        return legacy;
    }

    public synchronized byte[] toClient(ProxyCodec codec,int id,byte[] input,long src,long dst,long now) throws ProxyCodecException {
        codec.decode(id,input,new long[]{src,dst});
        int correlation;
        if(id==1374) {
            correlation=nextTag++;
            if(nextTag<=0)nextTag=1;
            add(src,dst,correlation,true,now);
        } else if(id==1375)correlation=take(src,dst,0,false,now);
        else throw new ProxyCodecException("Not a position query");
        return append(input,correlation);
    }
}
