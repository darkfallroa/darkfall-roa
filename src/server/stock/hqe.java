// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class hqe
extends jnc
implements hbm {
    private int bu = -1;
    public SFGUID Uk = null;
    public String iuI = null;
    public String hBp = "desc";
    public int hBq = SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal();
    public int SU = -1;
    public int SV = -1;

    hqe() {
        super(13845);
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }
}

