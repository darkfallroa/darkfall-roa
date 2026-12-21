// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationResult;

public class fbw
extends fbh
implements ekp {
    int nhn = -1;
    public int agqg = SFClanPlayerBindManagementOperationResult.ERROR_IN_PROCESSING.ordinal();

    fbw() {
        super(13866);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kve() {
        return this.agqg;
    }

    public void cli(int n) {
        this.agqg = n;
    }
}

