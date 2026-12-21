// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class grl
extends gqy {
    public static final int ajsb = 1;
    public static final int ajsc = 2;
    public static final int ajsd = 64;
    public int SkillType = 0;
    public int hjo = 0;
    public int ConfigType = 0;
    public boolean[] qjl = null;
    public boolean xoj = false;
    public nfj[] mfo = null;

    grl() {
        super(4619);
    }

    @Override
    public Object clone() {
        grl grl2 = (grl)super.clone();
        if (grl2 != null && this.qjl != null) {
            boolean[] blArray = new boolean[this.qjl.length];
            System.arraycopy(this.qjl, 0, blArray, 0, this.qjl.length);
            grl2.qjl = blArray;
        }
        if (grl2 != null && this.mfo != null) {
            this.ConfigType ^= 0x40;
            this.mfo = null;
        }
        return grl2;
    }
}

