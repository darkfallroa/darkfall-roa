// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationResult;

public class ang
extends jnc
implements hbm {
    int bu = -1;
    public int aJz = SFClanPlayerBindManagementOperationResult.ERROR_IN_PROCESSING.ordinal();

    ang() {
        super(13866);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int Ac() {
        return this.aJz;
    }

    public void eq(int n2) {
        this.aJz = n2;
    }
}

