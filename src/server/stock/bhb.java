// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFGUID;

class bhb {
    public static final int csg = 1;
    public static final int csh = 2;
    public static final int csi = 4;
    public static final int csj = 8;
    public static final int csk = 16;
    public static final int csl = 32;
    public int FO = 0;
    public SFCameraManager$CameraControllerTypes csm = null;
    public SFGUID[] fb = null;
    public boolean csn = false;

    public void reset() {
        this.FO = 0;
        this.csm = null;
        this.fb = null;
        this.csn = false;
    }
}

