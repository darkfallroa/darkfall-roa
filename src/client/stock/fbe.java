// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.util.SFGUID;

public class fbe
extends fbh
implements ekp {
    public int agpk = 0;
    public int aglz = SFClanOperationsResult.NO_RESULT.ordinal();
    public int nhn = -1;
    public SFGUID[] agpl = null;
    public int[] agpm = null;
    public int[] agpn = null;
    public String[] agpo = null;
    public int[] agpp = null;
    public int[] agpq = null;
    public int[] agpr = null;
    public int[] agps = null;
    public boolean[] agpt = null;
    public long[] agpu = null;
    public boolean[] ceem = null;

    fbe() {
        super(13846);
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

