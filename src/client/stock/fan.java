// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.util.SFGUID;

public class fan
extends fbh
implements ekp {
    public int nhn = -1;
    public int rjq = SFClanKOSOperationType.GetKosList.ordinal();
    public String FirstName = null;
    public String LastName = null;
    public SFGUID agou = null;
    public SFGUID aglw = null;

    fan() {
        super(13861);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

