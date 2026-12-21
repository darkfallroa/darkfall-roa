// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;

public class kdg
extends jnc
implements hbm {
    public int bu = -1;
    public int kkH = SFClanKOSOperationResultType.UNKNOWN_RESULT.ordinal();

    kdg() {
        super(13862);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

