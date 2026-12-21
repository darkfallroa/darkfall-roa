// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.util.SFGUID;

public class gvd
extends jnc
implements hbm {
    public int SU = -1;
    public int SV = 0;
    public int bu = -1;
    public SFGUID Uk = null;
    public int hJS = SFClanPoliticsTypes.ALLIED.ordinal();
    public boolean hJT = true;

    gvd() {
        super(13843);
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

