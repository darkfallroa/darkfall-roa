// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;

public class fao
extends fbh
implements ekp {
    public int nhn = -1;
    public int agov = SFClanKOSOperationResultType.UNKNOWN_RESULT.ordinal();

    fao() {
        super(13862);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

