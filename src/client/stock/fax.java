// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.util.SFGUID;

public class fax
extends fbh
implements ekp {
    private int nhn = -1;
    private SFGUID dqd = null;
    private SFGUID aglw = null;
    private int fne = -1;
    private int agpe = SFClanMemberOperations.NO_OPERATION.ordinal();

    fax() {
        super(13836);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public int kuy() {
        return this.fne;
    }

    public void cld(int n) {
        this.fne = n;
    }

    public SFGUID fkx() {
        return this.dqd;
    }

    public void aru(SFGUID sFGUID) {
        this.dqd = sFGUID;
    }

    public SFGUID ktz() {
        return this.aglw;
    }

    public void bgq(SFGUID sFGUID) {
        this.aglw = sFGUID;
    }

    public int kuz() {
        return this.agpe;
    }

    public void cle(int n) {
        this.agpe = n;
    }
}

