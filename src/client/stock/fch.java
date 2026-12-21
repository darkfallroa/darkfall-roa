// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.util.SFGUID;

public class fch
extends fbh
implements ekp {
    public int afxe = -1;
    public int afxf = 0;
    public int nhn = -1;
    public SFGUID dqd = null;
    public int aboi = SFClanPoliticsTypes.ALLIED.ordinal();
    public boolean agqw = true;

    fch() {
        super(13843);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }
}

