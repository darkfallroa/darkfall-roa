// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic;

final class SFCameraManager$ControllerStates
extends Enum {
    public static final /* enum */ SFCameraManager$ControllerStates NOT_CREATED = new SFCameraManager$ControllerStates("NOT_CREATED", 0);
    public static final /* enum */ SFCameraManager$ControllerStates ACTIVE = new SFCameraManager$ControllerStates("ACTIVE", 1);
    public static final /* enum */ SFCameraManager$ControllerStates INACTIVE = new SFCameraManager$ControllerStates("INACTIVE", 2);
    private static final /* synthetic */ SFCameraManager$ControllerStates[] bdxe;

    public static SFCameraManager$ControllerStates[] values() {
        return (SFCameraManager$ControllerStates[])bdxe.clone();
    }

    public static SFCameraManager$ControllerStates valueOf(String string) {
        return Enum.valueOf(SFCameraManager$ControllerStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCameraManager$ControllerStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCameraManager$ControllerStates[] qih() {
        return new SFCameraManager$ControllerStates[]{NOT_CREATED, ACTIVE, INACTIVE};
    }

    static {
        bdxe = SFCameraManager$ControllerStates.qih();
    }
}

