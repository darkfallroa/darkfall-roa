// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ggz
extends fda
implements hbm {
    public static final int hnw = 1;
    public static final int hnx = 2;
    public static final int hny = 3;
    public static final int hnz = 4;
    public static final int hnA = 5;
    public int hnB = 0;
    public int bu = -1;
    public SFGUID gce;
    public SFGUID Mb;
    public gkw[] hnC;
    public int ahJ = 0;
    public int hnD = 0;
    public float hnE;
    public SFGUID Uk;
    public int GU = -1;
    public int hnF = -1;
    public int cxE = -1;
    public int SkillType = 0;
    public int hnG = -1;
    public int[] hnH = null;
    public int[] hnI = null;

    ggz() {
        super(11781);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public static ggz a(sf sf2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        ggz ggz2 = (ggz)sf2.bR(11781);
        ggz2.hD(sFGUID);
        ggz2.Uk = sFGUID2;
        ggz2.gce = sFGUID3;
        ggz2.Mb = sFGUID4;
        return ggz2;
    }
}

