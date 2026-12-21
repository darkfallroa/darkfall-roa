// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

public class fca
extends fbh
implements ekp {
    private int nhn = -1;
    private int aglz = SFClanOperationsResult.NO_RESULT.ordinal();

    fca() {
        super(13839);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kva() {
        return this.aglz;
    }

    public void clf(int n) {
        this.aglz = n;
    }
}

