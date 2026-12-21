// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

public class iml
extends jnc
implements hbm {
    private int bu = -1;
    private int cvJ = SFClanOperationsResult.NO_RESULT.ordinal();

    iml() {
        super(13837);
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    public int Ol() {
        return this.cvJ;
    }

    public void hW(int n2) {
        this.cvJ = n2;
    }
}

