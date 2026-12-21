// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kfh
extends aox {
    public static final int dDG = 1;
    public static final int dDH = 2;
    public static final int dDM = 64;
    public int SkillType = 0;
    public int hQ = 0;
    public int ConfigType = 0;
    public boolean[] aYJ = null;
    public boolean dDN = false;
    public ldt[] aGP = null;

    kfh() {
        super(4619);
    }

    @Override
    public Object clone() {
        kfh kfh2 = (kfh)super.clone();
        if (kfh2 != null && this.aYJ != null) {
            boolean[] blArray = new boolean[this.aYJ.length];
            System.arraycopy(this.aYJ, 0, blArray, 0, this.aYJ.length);
            kfh2.aYJ = blArray;
        }
        if (kfh2 != null && this.aGP != null) {
            this.ConfigType ^= 0x40;
            this.aGP = null;
        }
        return kfh2;
    }
}

