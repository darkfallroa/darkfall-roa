// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;

public class ept
extends jnc
implements hbm {
    int bu = -1;
    public int fvo = SFClanKOSOperationResultType.UNKNOWN_RESULT.ordinal();

    ept() {
        super(13872);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int aFM() {
        return this.fvo;
    }

    public void rg(int n2) {
        this.fvo = n2;
    }
}

