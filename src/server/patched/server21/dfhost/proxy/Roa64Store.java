package dfhost.proxy;




public final class Roa64Store {
    public static final int RACE=1974, RACE_REPLY=1975, NAME=1977, NAME_REPLY=1978, INTERNAL=0x7f08;
    public static final class Request {
        public int type, race, gender;
        public long token;
        public String first="", last="";
    }
    public static final class Envelope {public int account;public Request request;}
    public static Envelope unwrap(byte[] bytes)throws ProxyCodecException{
        if(bytes==null||bytes.length>264)throw new ProxyCodecException("Invalid character service envelope");
        ProxyCodec.Source in=new ProxyCodec.Source(bytes,0,bytes.length);int type=in.i32(),account=in.i32();
        if(account<=0)throw new ProxyCodecException("Invalid authenticated account");
        byte[] payload=java.util.Arrays.copyOfRange(bytes,8,bytes.length);Envelope result=new Envelope();result.account=account;result.request=request(type,payload);return result;
    }
    public static boolean handles(int type){return type==RACE||type==NAME;}
    public static Request request(int type,byte[] bytes)throws ProxyCodecException{
        if(!handles(type)||bytes==null||bytes.length>256)throw new ProxyCodecException("Invalid character service request");
        ProxyCodec.Source in=new ProxyCodec.Source(bytes,0,bytes.length);Request r=new Request();r.type=type;
        if(in.u8()>1)throw new ProxyCodecException("Invalid service reliability flag");
        if(type==RACE)r.gender=in.i32();
        if(in.u16()!=240)throw new ProxyCodecException("Character token identifier is required");
        r.token=in.i64();if(r.token==0)throw new ProxyCodecException("Empty character token identifier");
        if(type==RACE){r.race=in.i32();if(r.race<1||r.race>6||r.gender<1||r.gender>2)throw new ProxyCodecException("Invalid race or gender");}
        else{
            r.first=ProxyCodec.readString(in);r.last=ProxyCodec.readString(in);
            if(r.first==null||r.last==null||!r.first.matches("[A-Za-z0-9]{3,20}")||!r.last.matches("[A-Za-z0-9]{3,20}"))
                throw new ProxyCodecException("Use 3 to 20 letters or digits for each name");
        }
        if(in.remaining()!=0)throw new ProxyCodecException("Trailing character service bytes");return r;
    }
    public static byte[] reply(boolean success,String message){
        ProxyCodec.Sink out=new ProxyCodec.Sink(128);out.u8(0);
        ProxyCodec.writeString(out,message==null?"":message);out.u8(success?1:0);return out.toByteArray();
    }
    public static byte[] envelope(int type,int account,byte[] request)throws ProxyCodecException{
        request(type,request);if(account<=0)throw new ProxyCodecException("Authenticated account required");
        ProxyCodec.Sink out=new ProxyCodec.Sink(request.length+8);out.i32(type);out.i32(account);out.bytes(request,0,request.length);return out.toByteArray();
    }
    private Roa64Store(){}
}
