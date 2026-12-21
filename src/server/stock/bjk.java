// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

public class bjk
extends jnc
implements hbm {
    private int bu = -1;
    private int cvJ = SFClanOperationsResult.NO_RESULT.ordinal();

    bjk() {
        super(13839);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int Ol() {
        return this.cvJ;
    }

    public void hW(int n2) {
        this.cvJ = n2;
    }
}

