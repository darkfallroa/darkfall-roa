// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.jni;

import spenefett.util.SFSize;
import spenefett.util.jni.SFJNStub;

public class SFJNIUtils {
    private static String bvks = null;
    public static SFJNIUtils bvkt = new SFJNIUtils();
    public static final int bvku = 0;
    public static final int bvkv = 0;
    public static final int bvkw = 1;
    public static final int bvkx = 2;
    public static final int bvky = 4;
    public static final int bvkz = 8;
    public static final int bvla = 16;
    public static final int bvlb = 32;
    public static final int bvlc = 64;
    public static final int bvld = 128;
    public static final int bvle = 256;
    public static final int bvlf = 512;
    public static final int bvlg = 1024;
    public static final int bvlh = 2048;
    public static final int bvli = 4096;
    public static final int bvlj = 8192;
    public static final int bvlk = 16384;
    public static final int bvll = 32768;
    public static final int bvlm = 65536;
    public static final int bvln = 131072;
    public static final int bvlo = 262144;
    public static final int bvlp = 524288;
    public static final int bvlq = 0x100000;
    public static final int bvlr = 0x200000;

    private native String getDFBasePath();

    public native void sleep(int var1);

    private SFJNIUtils() {
        System.loadLibrary("SFJNIUtils");
        bvks = this.getDFBasePath();
        System.out.println("BasePath='" + bvks + "'");
    }

    public static String getBasePath() {
        return bvks;
    }

    public static String getRegistryValue(String string) {
        return SFJNStub.getRegistryValue(string);
    }

    public SFSize getSinglelineTextSize(String string, int n, int n2, boolean bl, String string2) {
        float[] fArray = SFJNStub.getSinglelineTextSize(string, n, n2, bl, string2);
        return new SFSize((int)fArray[0], (int)fArray[1]);
    }

    public SFSize getMultilineTextSize(String string, int n, int n2, boolean bl, String string2, int n3, int n4) {
        float[] fArray = SFJNStub.getMultilineTextSize(string, n, n2, bl, string2, n3, n4);
        return new SFSize((int)fArray[0], (int)fArray[1]);
    }

    public native String clipboardRead();

    public native boolean clipboardWrite(String var1);

    public native int getTickCount();

    public native long buf(String var1);

    public native boolean acj(long var1);

    public native boolean aad(long var1, int var3);

    public native boolean ack(long var1);
}

