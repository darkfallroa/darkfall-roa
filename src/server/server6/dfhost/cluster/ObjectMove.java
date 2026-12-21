package dfhost.cluster;













public final class ObjectMove {
    private ObjectMove() {}


    public static final int TYPE = 0x7F01;
    public static final int LENGTH = 28;

    public static byte[] encode(float x, float y, float z, float qx, float qy, float qz, float qw) {
        byte[] b = new byte[LENGTH];
        PosData.putInt(b, 0, Float.floatToRawIntBits(x));
        PosData.putInt(b, 4, Float.floatToRawIntBits(y));
        PosData.putInt(b, 8, Float.floatToRawIntBits(z));
        PosData.putInt(b, 12, Float.floatToRawIntBits(qx));
        PosData.putInt(b, 16, Float.floatToRawIntBits(qy));
        PosData.putInt(b, 20, Float.floatToRawIntBits(qz));
        PosData.putInt(b, 24, Float.floatToRawIntBits(qw));
        return b;
    }


    public static float[] decode(byte[] b) {
        if (b == null || b.length != LENGTH) throw new IllegalArgumentException("ObjectMove payload must be " + LENGTH + " bytes");
        float[] f = new float[7];
        for (int i = 0; i < 7; i++) f[i] = Float.intBitsToFloat(PosData.getInt(b, 4 * i));
        return f;
    }
}
