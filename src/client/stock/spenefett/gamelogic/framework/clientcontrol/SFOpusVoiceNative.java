// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFOpusVoiceNative {
    private static final String[] LIBRARY_NAMES = new String[]{"SF3DEngine", "SFMiddleWare"};
    public static final int MAX_PACKET_BYTES = 1276;
    private static final boolean Available;
    private static boolean Initialized;

    private SFOpusVoiceNative() {
    }

    private static boolean isAlreadyLoadedInAnotherClassLoader(Throwable throwable) {
        if (throwable == null || !(throwable instanceof UnsatisfiedLinkError)) {
            return false;
        }
        String string = throwable.getMessage();
        return string != null && string.indexOf("already loaded in another classloader") >= 0;
    }

    public static boolean isAvailable() {
        return Available;
    }

    public static boolean isInitialized() {
        return Initialized;
    }

    public static synchronized boolean initialize(int n) {
        if (!Available) {
            return false;
        }
        if (Initialized) {
            return true;
        }
        try {
            Initialized = SFOpusVoiceNative.nativeInit(n);
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            nhv.aav(5, "SFOpusVoiceNative", "nativeInit unresolved: " + String.valueOf(unsatisfiedLinkError));
            Initialized = false;
        }
        return Initialized;
    }

    public static synchronized void shutdown() {
        if (!Available || !Initialized) {
            return;
        }
        try {
            SFOpusVoiceNative.nativeShutdown();
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            // empty catch block
        }
        Initialized = false;
    }

    public static void startCapture() {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeStartCapture();
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void stopCapture() {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeStopCapture();
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setPushToTalkActive(boolean bl) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetPushToTalkActive(bl);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setBitrate(int n) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetBitrate(n);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setMicGain(float f) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetMicGain(f);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void tick() {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeTick();
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static int pollEncodedFrame(byte[] byArray, int[] nArray) {
        if (!Available || !Initialized) {
            return 0;
        }
        if (byArray == null || nArray == null || nArray.length < 3) {
            return 0;
        }
        try {
            return SFOpusVoiceNative.nativePollEncodedFrame(byArray, nArray);
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return 0;
        }
    }

    public static void enqueueFrame(long l, int n, int n2, byte[] byArray) {
        if (byArray == null) {
            return;
        }
        SFOpusVoiceNative.enqueueFrame(l, n, n2, byArray, byArray.length);
    }

    public static void enqueueFrame(long l, int n, int n2, byte[] byArray, int n3) {
        if (!Available || !Initialized || byArray == null || n3 <= 0 || n3 > byArray.length) {
            return;
        }
        try {
            SFOpusVoiceNative.nativeEnqueueFrame(l, n, n2, byArray, n3);
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            // empty catch block
        }
    }

    public static void setSpeakerPosition(long l, float f, float f2, float f3) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetSpeakerPosition(l, f, f2, f3);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setSpeakerMuted(long l, boolean bl) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetSpeakerMuted(l, bl);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setSpeakerVolume(long l, float f) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetSpeakerVolume(l, f);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setPartyPushToTalkActive(boolean bl) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetPartyPushToTalkActive(bl);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setPartyCallActive(boolean bl) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetPartyCallActive(bl);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setVoiceActivation(boolean bl, int n) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetVoiceActivation(bl, n);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static boolean isVoiceActivationOpen() {
        if (!Available || !Initialized) {
            return false;
        }
        try {
            return SFOpusVoiceNative.nativeIsVoiceActivationOpen();
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return false;
        }
    }

    public static void setSpeakerFlat(long l, boolean bl) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetSpeakerFlat(l, bl);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setAllMuted(boolean bl) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetAllMuted(bl);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static void setMasterVolume(float f) {
        if (Available && Initialized) {
            try {
                SFOpusVoiceNative.nativeSetMasterVolume(f);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                // empty catch block
            }
        }
    }

    public static long pollDecodedSpeaker() {
        if (!Available || !Initialized) {
            return 0L;
        }
        try {
            return SFOpusVoiceNative.nativePollDecodedSpeaker();
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return 0L;
        }
    }

    public static String pollPlaybackDebugStats() {
        if (!Available || !Initialized) {
            return null;
        }
        try {
            return SFOpusVoiceNative.nativePollPlaybackDebugStats();
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return null;
        }
    }

    public static int getRecordDeviceCount() {
        if (!Available) {
            return 0;
        }
        try {
            return SFOpusVoiceNative.nativeGetRecordDeviceCount();
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return 0;
        }
    }

    public static String getRecordDeviceName(int n) {
        if (!Available) {
            return "";
        }
        try {
            return SFOpusVoiceNative.nativeGetRecordDeviceName(n);
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return "";
        }
    }

    public static long getUDPVoiceDirectHookPtr() {
        if (!Available) {
            return 0L;
        }
        try {
            return SFOpusVoiceNative.nativeGetUDPVoiceDirectHookPtr();
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return 0L;
        }
    }

    private static native boolean nativeInit(int var0);

    private static native void nativeShutdown();

    private static native void nativeStartCapture();

    private static native void nativeStopCapture();

    private static native void nativeSetPushToTalkActive(boolean var0);

    private static native void nativeSetBitrate(int var0);

    private static native void nativeSetMicGain(float var0);

    private static native void nativeTick();

    private static native int nativePollEncodedFrame(byte[] var0, int[] var1);

    private static native void nativeEnqueueFrame(long var0, int var2, int var3, byte[] var4, int var5);

    private static native void nativeSetSpeakerPosition(long var0, float var2, float var3, float var4);

    private static native void nativeSetSpeakerMuted(long var0, boolean var2);

    private static native void nativeSetSpeakerVolume(long var0, float var2);

    private static native void nativeSetAllMuted(boolean var0);

    private static native void nativeSetPartyPushToTalkActive(boolean var0);

    private static native void nativeSetPartyCallActive(boolean var0);

    private static native void nativeSetVoiceActivation(boolean var0, int var1);

    private static native boolean nativeIsVoiceActivationOpen();

    private static native void nativeSetSpeakerFlat(long var0, boolean var2);

    private static native void nativeSetMasterVolume(float var0);

    private static native long nativePollDecodedSpeaker();

    private static native String nativePollPlaybackDebugStats();

    private static native int nativeGetRecordDeviceCount();

    private static native String nativeGetRecordDeviceName(int var0);

    private static native long nativeGetUDPVoiceDirectHookPtr();

    static {
        boolean bl = false;
        Throwable throwable = null;
        try {
            for (int i = 0; i < LIBRARY_NAMES.length && !bl; ++i) {
                if ("SFMiddleWare".equals(LIBRARY_NAMES[i])) {
                    bl = true;
                    break;
                }
                try {
                    System.loadLibrary(LIBRARY_NAMES[i]);
                    bl = true;
                    continue;
                }
                catch (Throwable throwable2) {
                    if (SFOpusVoiceNative.isAlreadyLoadedInAnotherClassLoader(throwable2)) {
                        bl = true;
                        continue;
                    }
                    throwable = throwable2;
                }
            }
        }
        catch (Throwable throwable3) {
            throwable = throwable3;
        }
        if (!bl) {
            nhv.aav(5, "SFOpusVoiceNative", "loadLibrary for voice failed; voice will be disabled: " + String.valueOf(throwable));
        }
        Available = bl;
    }
}

