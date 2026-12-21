// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.util.SFGUID;

public class gwe
extends jnc
implements hbm {
    public int hKG = 0;
    public int cvJ = SFClanOperationsResult.NO_RESULT.ordinal();
    public int bu = -1;
    public SFGUID[] hKH = null;
    public int[] hKI = null;
    public String[] hKJ = null;
    public int[] hKK = null;
    public int[] hKL = null;
    public int[] hKM = null;
    public boolean[] hKN = null;
    public long[] hKO = null;

    gwe() {
        super(13846);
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

