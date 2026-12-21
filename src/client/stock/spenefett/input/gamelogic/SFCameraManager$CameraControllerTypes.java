// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic;

public final class SFCameraManager$CameraControllerTypes
extends Enum {
    public static final /* enum */ SFCameraManager$CameraControllerTypes ANIMATED = new SFCameraManager$CameraControllerTypes("ANIMATED", 0);
    public static final /* enum */ SFCameraManager$CameraControllerTypes BOAT = new SFCameraManager$CameraControllerTypes("BOAT", 1);
    public static final /* enum */ SFCameraManager$CameraControllerTypes CANNON = new SFCameraManager$CameraControllerTypes("CANNON", 2);
    public static final /* enum */ SFCameraManager$CameraControllerTypes DEATH = new SFCameraManager$CameraControllerTypes("DEATH", 3);
    public static final /* enum */ SFCameraManager$CameraControllerTypes FIRST_PERSON = new SFCameraManager$CameraControllerTypes("FIRST_PERSON", 4);
    public static final /* enum */ SFCameraManager$CameraControllerTypes GANKMODE = new SFCameraManager$CameraControllerTypes("GANKMODE", 5);
    public static final /* enum */ SFCameraManager$CameraControllerTypes GUNTANK = new SFCameraManager$CameraControllerTypes("GUNTANK", 6);
    public static final /* enum */ SFCameraManager$CameraControllerTypes GUNTANK_ALTERNATIVE_VIEW = new SFCameraManager$CameraControllerTypes("GUNTANK_ALTERNATIVE_VIEW", 7);
    public static final /* enum */ SFCameraManager$CameraControllerTypes MOUNT = new SFCameraManager$CameraControllerTypes("MOUNT", 8);
    public static final /* enum */ SFCameraManager$CameraControllerTypes SIMPLE_ANIMATED = new SFCameraManager$CameraControllerTypes("SIMPLE_ANIMATED", 9);
    public static final /* enum */ SFCameraManager$CameraControllerTypes THIRD_PERSON = new SFCameraManager$CameraControllerTypes("THIRD_PERSON", 10);
    public static final /* enum */ SFCameraManager$CameraControllerTypes BARBER_CAM = new SFCameraManager$CameraControllerTypes("BARBER_CAM", 11);
    public static final /* enum */ SFCameraManager$CameraControllerTypes DYE_CAM = new SFCameraManager$CameraControllerTypes("DYE_CAM", 12);
    private static final /* synthetic */ SFCameraManager$CameraControllerTypes[] bdxd;

    public static SFCameraManager$CameraControllerTypes[] values() {
        return (SFCameraManager$CameraControllerTypes[])bdxd.clone();
    }

    public static SFCameraManager$CameraControllerTypes valueOf(String string) {
        return Enum.valueOf(SFCameraManager$CameraControllerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCameraManager$CameraControllerTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCameraManager$CameraControllerTypes[] qig() {
        return new SFCameraManager$CameraControllerTypes[]{ANIMATED, BOAT, CANNON, DEATH, FIRST_PERSON, GANKMODE, GUNTANK, GUNTANK_ALTERNATIVE_VIEW, MOUNT, SIMPLE_ANIMATED, THIRD_PERSON, BARBER_CAM, DYE_CAM};
    }

    static {
        bdxd = SFCameraManager$CameraControllerTypes.qig();
    }
}

