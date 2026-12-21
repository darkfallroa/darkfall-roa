// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

public final class SFCameraKeyframePath$Easing
extends Enum {
    public static final /* enum */ SFCameraKeyframePath$Easing LINEAR = new SFCameraKeyframePath$Easing("LINEAR", 0);
    public static final /* enum */ SFCameraKeyframePath$Easing SMOOTH = new SFCameraKeyframePath$Easing("SMOOTH", 1);
    private static final /* synthetic */ SFCameraKeyframePath$Easing[] ckxa;

    public static SFCameraKeyframePath$Easing[] values() {
        return (SFCameraKeyframePath$Easing[])ckxa.clone();
    }

    public static SFCameraKeyframePath$Easing valueOf(String string) {
        return Enum.valueOf(SFCameraKeyframePath$Easing.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCameraKeyframePath$Easing() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCameraKeyframePath$Easing[] wcw() {
        return new SFCameraKeyframePath$Easing[]{LINEAR, SMOOTH};
    }

    static {
        ckxa = SFCameraKeyframePath$Easing.wcw();
    }
}

