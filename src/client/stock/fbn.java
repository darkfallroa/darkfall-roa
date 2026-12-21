// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;
import spenefett.util.SFGUID;

public class fbn
extends fbh
implements ekp {
    public int nhn = -1;
    public int agpw = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();
    public String agpx = "";
    public int[] agpy = new int[0];
    public SFGUID abab = SFGUID.DUMMY_GUID;

    fbn() {
        super(13958);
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

