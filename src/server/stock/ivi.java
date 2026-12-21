// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.util.SFGUID;

public class ivi
extends jnc
implements hbm {
    private int bu = -1;
    public int cW = SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal();
    public int jiS = 0;
    public SFGUID[] boo = null;
    public boolean[] jiT = null;

    ivi() {
        super(13870);
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }
}

