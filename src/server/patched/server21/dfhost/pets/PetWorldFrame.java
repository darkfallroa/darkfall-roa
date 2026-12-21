package dfhost.pets;

import dfhost.frontend.Guid;
import dfhost.proxy.ProxyCodecException;
import java.io.*;


public final class PetWorldFrame {
    public static final int TYPE = 0x7f0a, SUMMON = 0, HEARTBEAT = 1, DISMISS = 2, STATUS = 3;
    public static final int SERVICE_SPACE = 8, SERVICE_OBJECT = 2507;
    public final int action, status;
    public final long generation;
    public final String pet, nickname;
    public final float x, y, z, yaw;
    public PetWorldFrame(int action, long generation, String pet, String nickname, float x, float y, float z, float yaw, int status) {
        this.action=action; this.generation=generation; this.pet=pet; this.nickname=nickname;
        this.x=x; this.y=y; this.z=z; this.yaw=yaw; this.status=status;
        if (action < SUMMON || action > STATUS || generation <= 0 || status < 0 || status > 2
                || pet == null || nickname == null || pet.length() > 128 || nickname.length() > 20
                || !pet.isEmpty() && !pet.matches("r_Pet [A-Za-z0-9 _-]{1,122}")
                || !nickname.isEmpty() && (!nickname.matches("[A-Za-z0-9]{3,20}") || nickname.replaceAll("[^0-9]", "").length()>2)
                || (action == SUMMON || action == HEARTBEAT) && pet.isEmpty()
                || !finite(x) || !finite(y) || !finite(z) || !finite(yaw)
                || Math.abs(x)>1000000 || Math.abs(z)>1000000 || Math.abs(y)>100000 || Math.abs(yaw)>100)
            throw new IllegalArgumentException("Invalid server pet control");
    }
    private static boolean finite(float value) { return !Float.isNaN(value) && !Float.isInfinite(value); }
    public byte[] encode() {
        try {
            ByteArrayOutputStream bytes=new ByteArrayOutputStream(128);DataOutputStream out=new DataOutputStream(bytes);
            out.writeByte(1);out.writeByte(action);out.writeLong(generation);out.writeByte(status);
            out.writeUTF(pet);out.writeUTF(nickname);out.writeFloat(x);out.writeFloat(y);out.writeFloat(z);out.writeFloat(yaw);
            out.flush();return bytes.toByteArray();
        }catch(IOException impossible){throw new IllegalStateException(impossible);}
    }
    public static PetWorldFrame decode(byte[] bytes) throws ProxyCodecException {
        if(bytes==null||bytes.length>512)throw new ProxyCodecException("Invalid server pet control size");
        try{
            DataInputStream in=new DataInputStream(new ByteArrayInputStream(bytes));
            if(in.readUnsignedByte()!=1)throw new ProxyCodecException("Unknown server pet control version");
            int action=in.readUnsignedByte();long generation=in.readLong();int status=in.readUnsignedByte();
            String pet=in.readUTF(),nickname=in.readUTF();
            PetWorldFrame frame=new PetWorldFrame(action,generation,pet,nickname,in.readFloat(),in.readFloat(),in.readFloat(),in.readFloat(),status);
            if(in.available()!=0)throw new ProxyCodecException("Trailing server pet control bytes");
            return frame;
        }catch(IOException|IllegalArgumentException error){throw new ProxyCodecException("Invalid server pet control: "+error.getMessage());}
    }
    public static long service(int node) { return Guid.make(node,SERVICE_SPACE,SERVICE_OBJECT); }
    public static boolean permitted(int peer,int own,long source,long target,PetWorldFrame message) {
        if (peer != Guid.node(source) || own != Guid.node(target)) return false;
        if(message.action==STATUS)
            return peer>=400&&peer<500&&own>=300&&own<400&&Guid.os(source)==SERVICE_SPACE&&Guid.obj(source)==SERVICE_OBJECT
                &&Guid.os(target)>=50000&&Guid.os(target)<0x100000&&Guid.obj(target)==50;
        return peer>=300&&peer<400&&own>=400&&own<500&&Guid.os(source)>=50000&&Guid.os(source)<0x100000&&Guid.obj(source)==50
                &&target==service(own);
    }
}
