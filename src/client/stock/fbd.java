// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class fbd
extends fbh
implements ekp {
    private int nhn = -1;
    public SFGUID dqd = null;
    public String agpi = null;
    public int agpj = -1;
    public String ablp = "desc";
    public int aggz = SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal();
    public int afxe = -1;
    public int afxf = -1;

    fbd() {
        super(13845);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }
}

