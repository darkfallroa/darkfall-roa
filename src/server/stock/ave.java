// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ave
extends fda
implements hbm {
    public static final int bjY = 1;
    public static final int bjZ = 2;
    public static final int bka = 3;
    public static final int bkb = 4;
    public static final int bkc = 5;
    public int bu = -1;
    public int RV = 0;
    public int bkd = -1;
    public String bke = null;
    public String ResourceName = null;
    public int bkf = -1;
    public gzx bkg;
    public SFGUID Mb = null;
    public int bkh = -1;

    public void a(ave ave2) {
        this.bu = ave2.bu;
        this.RV = ave2.RV;
        this.bkd = ave2.bkd;
        this.bke = ave2.bke;
        this.ResourceName = ave2.ResourceName;
        this.bkf = ave2.bkf;
        this.bkg = ave2.bkg;
        this.Mb = ave2.Mb;
        this.bkh = ave2.bkh;
    }

    @Deprecated
    private ave() {
        super(0);
    }

    protected ave(int n2) {
        super(n2);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

