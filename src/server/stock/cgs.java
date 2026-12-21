// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cgs
extends aox {
    public static final int dDG = 1;
    public static final int dDH = 2;
    public static final int dDI = 4;
    public static final int dDJ = 8;
    public static final int dDK = 16;
    public static final int dDL = 32;
    public static final int dDM = 64;
    public int SkillType = 0;
    public int hQ = 0;
    public int ConfigType = 0;
    public boolean[] aYJ = null;
    public boolean dDN = false;
    public SFGUID TargetObjectGUID = null;
    public SFGUID IU = null;
    public int TargetResourceType = 0;
    public SFVector3 TargetPosition = null;
    public int dBD = 0;
    public int dBE = 0;
    public SFVector3 Position = null;
    public jei Rotation = null;
    public double hT = 0.0;
    public ldt[] aGP = null;

    cgs() {
        super(4617);
    }

    @Override
    public Object clone() {
        cgs cgs2 = (cgs)super.clone();
        if (cgs2 != null && this.aYJ != null) {
            boolean[] blArray = new boolean[this.aYJ.length];
            System.arraycopy(this.aYJ, 0, blArray, 0, this.aYJ.length);
            cgs2.aYJ = blArray;
        }
        if (cgs2 != null && this.aGP != null) {
            this.ConfigType ^= 0x40;
            this.aGP = null;
        }
        return cgs2;
    }

    public static cgs d(sf sf2) {
        return (cgs)sf2.bR(4617);
    }
}

