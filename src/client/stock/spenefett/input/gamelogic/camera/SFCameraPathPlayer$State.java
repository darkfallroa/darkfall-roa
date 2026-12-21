// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

public final class SFCameraPathPlayer$State
extends Enum {
    public static final /* enum */ SFCameraPathPlayer$State STOPPED = new SFCameraPathPlayer$State("STOPPED", 0);
    public static final /* enum */ SFCameraPathPlayer$State PLAYING = new SFCameraPathPlayer$State("PLAYING", 1);
    public static final /* enum */ SFCameraPathPlayer$State PAUSED = new SFCameraPathPlayer$State("PAUSED", 2);
    private static final /* synthetic */ SFCameraPathPlayer$State[] ckxs;

    public static SFCameraPathPlayer$State[] values() {
        return (SFCameraPathPlayer$State[])ckxs.clone();
    }

    public static SFCameraPathPlayer$State valueOf(String string) {
        return Enum.valueOf(SFCameraPathPlayer$State.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCameraPathPlayer$State() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCameraPathPlayer$State[] wde() {
        return new SFCameraPathPlayer$State[]{STOPPED, PLAYING, PAUSED};
    }

    static {
        ckxs = SFCameraPathPlayer$State.wde();
    }
}

