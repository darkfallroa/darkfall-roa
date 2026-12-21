// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input;

public final class SFCameraControllerTypes
extends Enum {
    public static final /* enum */ SFCameraControllerTypes NO_CAMERA_CONTROLLER = new SFCameraControllerTypes("NO_CAMERA_CONTROLLER", 0);
    public static final /* enum */ SFCameraControllerTypes CAMERA_BEZIER_CONTROLLER = new SFCameraControllerTypes("CAMERA_BEZIER_CONTROLLER", 1);
    public static final /* enum */ SFCameraControllerTypes CAMERA_SPHERE_CONTROLLER = new SFCameraControllerTypes("CAMERA_SPHERE_CONTROLLER", 2);
    public static final /* enum */ SFCameraControllerTypes CAMERA_POS_ROT_RELATION = new SFCameraControllerTypes("CAMERA_POS_ROT_RELATION", 3);
    private static final /* synthetic */ SFCameraControllerTypes[] bczj;

    public static SFCameraControllerTypes[] values() {
        return (SFCameraControllerTypes[])bczj.clone();
    }

    public static SFCameraControllerTypes valueOf(String string) {
        return Enum.valueOf(SFCameraControllerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCameraControllerTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCameraControllerTypes[] qfp() {
        return new SFCameraControllerTypes[]{NO_CAMERA_CONTROLLER, CAMERA_BEZIER_CONTROLLER, CAMERA_SPHERE_CONTROLLER, CAMERA_POS_ROT_RELATION};
    }

    static {
        bczj = SFCameraControllerTypes.qfp();
    }
}

