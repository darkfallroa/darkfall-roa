// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class grh
extends gqy {
    public static final int ajrk = 1;
    public static final int ajrl = 2;
    public static final int ajrm = 4;
    public static final int ajrn = 8;
    public static final int ajro = 16;
    public static final int ajrp = 32;
    public static final int ajrq = 64;
    public static final int ajrr = 128;
    public static final int ajrs = 256;
    public static final int ajrt = 512;
    public static final int cqyo = 1024;
    public int SkillType = 0;
    public int hjo = 0;
    public int ConfigType = 0;
    public boolean[] qjl = null;
    public boolean xoj = false;
    public SFGUID TargetObjectGUID = null;
    public SFGUID xok = null;
    public SFGUID njt = null;
    public int TargetResourceType = 0;
    public SFVector3 TargetPosition = null;
    public int xep = 0;
    public int xeq = 0;
    public int[] corj = null;
    public SFVector3 Position = null;
    public nir Rotation = null;
    public double dbh = 0.0;
    public nfj[] mfo = null;
    public int ajru = 0;
    public int ajrv = 0;
    public boolean ajrw = false;
    public boolean xoi = false;
    public SFGUID[] xol = null;
    public SFGUID[] xom = null;
    public boolean[] xon = null;

    grh() {
        super(4617);
    }

    @Override
    public Object clone() {
        Object[] objectArray;
        grh grh2 = (grh)super.clone();
        if (grh2 != null && this.qjl != null) {
            objectArray = new boolean[this.qjl.length];
            System.arraycopy(this.qjl, 0, objectArray, 0, this.qjl.length);
            grh2.qjl = objectArray;
        }
        if (grh2 != null && this.corj != null) {
            objectArray = new int[this.corj.length];
            System.arraycopy(this.corj, 0, objectArray, 0, this.corj.length);
            grh2.corj = (int[])objectArray;
        }
        if (grh2 != null && this.mfo != null) {
            this.ConfigType ^= 0x40;
            this.mfo = null;
        }
        return grh2;
    }

    public static grh aae(ndj ndj2) {
        return (grh)ndj2.atl(4617);
    }
}

