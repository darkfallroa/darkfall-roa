// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class gqv
extends lxm
implements hbm {
    public int bu = -1;
    public String fG = null;
    public int SU = 0;
    public int SV = 0;
    public String hBp = "asc";
    public int hBq = SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal();
    public boolean hBr = false;
    public SFGUID kb = null;

    gqv() {
        super(18702);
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

