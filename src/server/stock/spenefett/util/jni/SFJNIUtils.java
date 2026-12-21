// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.jni;

import spenefett.util.SFSize;

public class SFJNIUtils {
    private static String lsa = null;
    public static SFJNIUtils lsb = new SFJNIUtils();
    public static final int lsc = 0;
    public static final int lsd = 0;
    public static final int lse = 1;
    public static final int lsf = 2;
    public static final int lsg = 4;
    public static final int lsh = 8;
    public static final int lsi = 16;
    public static final int lsj = 32;
    public static final int lsk = 64;
    public static final int lsl = 128;
    public static final int lsm = 256;
    public static final int lsn = 512;
    public static final int lso = 1024;
    public static final int lsp = 2048;
    public static final int lsq = 4096;
    public static final int lsr = 8192;
    public static final int lss = 16384;
    public static final int lst = 32768;
    public static final int lsu = 65536;
    public static final int lsv = 131072;
    public static final int lsw = 262144;
    public static final int lsx = 524288;
    public static final int lsy = 0x100000;
    public static final int lsz = 0x200000;

    private native String getDFBasePath();

    private native String getDFRegistryValue(String var1);

    public native void sleep(int var1);

    private SFJNIUtils() {
        System.loadLibrary("SFJNIUtils");
        lsa = this.getDFBasePath();
        System.out.println("BasePath='" + lsa + "'");
    }

    public static String getBasePath() {
        return lsa;
    }

    public static String getRegistryValue(String string) {
        return lsb.getDFRegistryValue(string);
    }

    public native SFSize getSinglelineTextSize(String var1, int var2, int var3, boolean var4, String var5);

    public native SFSize getMultilineTextSize(String var1, int var2, int var3, boolean var4, String var5, int var6, int var7);

    public native String clipboardRead();

    public native boolean clipboardWrite(String var1);

    public native int getTickCount();

    public native int globalMutexOpen(String var1);

    public native boolean globalMutexClose(int var1);

    public native boolean globalMutexLock(int var1, int var2);

    public native boolean globalMutexUnlock(int var1);
}

