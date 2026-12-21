// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNStub;
import sun.misc.Unsafe;

public final class nse {
    public static final int bvkp = 1;
    public static final int[] bvkq = new int[]{0, 4};
    protected static Unsafe bvkr = nse.sul();

    protected static Unsafe sul() {
        try {
            Field field = Unsafe.class.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            return (Unsafe)field.get(null);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final void aaa(long[] lArray, float f) {
        bvkr.putFloat(lArray[0], f);
    }

    public static final void aab(long[] lArray, float f) {
        bvkr.putFloat(lArray[1], f);
    }

    public static final void aaa(long[] lArray, ncy ncy2) {
        nse.aaa(lArray[2], ncy2);
    }

    public static final void aab(long[] lArray, ncy ncy2) {
        nse.aaa(lArray[3], ncy2);
    }

    public static final void aaa(long l, SFVector3 sFVector3) {
        SFJNStub.quadParticleSystemMove(l, sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public static final void quadParticleSystemDelete(long l) {
        SFJNStub.quadParticleSystemDelete(l);
    }

    protected static final void aaa(long l, ncy ncy2) {
        float f = ncy2.boob;
        float f2 = ncy2.ifl;
        float f3 = ncy2.booc;
        float f4 = ncy2.bood;
        bvkr.putFloat(l, f);
        bvkr.putFloat(l + 4L, f2);
        bvkr.putFloat(l + 8L, f3);
        bvkr.putFloat(l + 12L, f4);
    }

    public static final long[] aaf(int n, long l) {
        long[] lArray = new long[bvkq[n]];
        SFJNStub.mapNativeAddresses(n, l, lArray);
        if (lArray[0] == 0L) {
            lArray = null;
            nhv.aav(5, "EngineAccess", " no address for object type " + n + " with guid " + l);
        }
        return lArray;
    }
}

