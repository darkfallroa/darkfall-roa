// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.util.SFGUID;

public class fbs
extends fbh
implements ekp {
    private int nhn = -1;
    public int agn = SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal();
    public int agqc = 0;
    public SFGUID[] aghw = null;
    public boolean[] agqd = null;

    fbs() {
        super(13870);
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

