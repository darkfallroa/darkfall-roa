// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationType;
import spenefett.util.SFGUID;

public class fbv
extends fbh
implements ekp {
    public int nhn = -1;
    public SFGUID dqd = null;
    public SFGUID aglw = null;
    public int agqf = SFClanPlayerBindManagementOperationType.NO_OPERATION.ordinal();

    fbv() {
        super(13865);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kvd() {
        return this.agqf;
    }

    public void clh(int n) {
        this.agqf = n;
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
}

