// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;

public class fad
extends fbh
implements ekp {
    int nhn = -1;
    public int agnx = SFClanKOSOperationResultType.UNKNOWN_RESULT.ordinal();

    fad() {
        super(13872);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kur() {
        return this.agnx;
    }

    public void cky(int n) {
        this.agnx = n;
    }
}

