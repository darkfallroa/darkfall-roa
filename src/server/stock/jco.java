// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.util.SFGUID;

public class jco
extends jnc
implements hbm {
    public int bu = -1;
    public int FO = SFClanKOSOperationType.GetKosList.ordinal();
    public SFGUID jvY = null;
    public SFGUID kc = null;

    jco() {
        super(13861);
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

