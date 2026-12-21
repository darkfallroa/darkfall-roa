// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

public final class SFCameraOrbitController$Mode
extends Enum {
    public static final /* enum */ SFCameraOrbitController$Mode NONE = new SFCameraOrbitController$Mode("NONE", 0);
    public static final /* enum */ SFCameraOrbitController$Mode ORBIT = new SFCameraOrbitController$Mode("ORBIT", 1);
    public static final /* enum */ SFCameraOrbitController$Mode FOLLOW = new SFCameraOrbitController$Mode("FOLLOW", 2);
    private static final /* synthetic */ SFCameraOrbitController$Mode[] ckxk;

    public static SFCameraOrbitController$Mode[] values() {
        return (SFCameraOrbitController$Mode[])ckxk.clone();
    }

    public static SFCameraOrbitController$Mode valueOf(String string) {
        return Enum.valueOf(SFCameraOrbitController$Mode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCameraOrbitController$Mode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCameraOrbitController$Mode[] wcy() {
        return new SFCameraOrbitController$Mode[]{NONE, ORBIT, FOLLOW};
    }

    static {
        ckxk = SFCameraOrbitController$Mode.wcy();
    }
}

