// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

public class fay
extends fbh
implements ekp {
    private int nhn = -1;
    private int aglz = SFClanOperationsResult.NO_RESULT.ordinal();

    fay() {
        super(13837);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public int kva() {
        return this.aglz;
    }

    public void clf(int n) {
        this.aglz = n;
    }
}

