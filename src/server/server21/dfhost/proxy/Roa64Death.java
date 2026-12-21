package dfhost.proxy;


public final class Roa64Death {
    public static byte[] knockdown(ProxyCodec codec,byte[] payload,long src,long dst)throws ProxyCodecException {
        codec.decode(418,payload,new long[]{src,dst});
        if(payload.length!=17)throw new ProxyCodecException("Unexpected Infinite knockdown layout");
        byte[] output=new byte[18];
        System.arraycopy(payload,0,output,0,9);

        output[9]=0;
        System.arraycopy(payload,9,output,10,8);
        return output;
    }
    private Roa64Death(){}
}
