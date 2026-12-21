// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class jlj
extends etv {
    private int jJL;
    private w jJM;
    private SFGUID L = null;
    private String ml;

    public jlj() {
        super(SFPersistenceWorkerType.UPDATE_CLAN_BAN_LIST);
    }

    public void a(w w2, SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerUpdateClanBanList", "setStoragePSOAndCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.jJM = w2;
        this.L = sFGUID;
    }

    @Override
    protected void x() {
        this.jJL = 0;
        this.ml = null;
    }

    @Override
    protected void y() {
        if (this.L == null) {
            this.pI("ClanGUID is invalid");
            return;
        }
        if (this.jJM == null) {
            this.pI("StorageClan is null");
            return;
        }
        String string = "DELETE FROM clan_banned_list WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND ClanGUID=" + this.L.getGUID();
        this.a(string, null, false);
        ++this.jJL;
        SFGUID[] sFGUIDArray = this.jJM.ag;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            return;
        }
        string = null;
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            string = string == null ? "INSERT INTO clan_banned_list(`GameID`,`WorldID`,`ClanGUID`,`CharacterID`) VALUES (" + hip.bba + "," + hip.bbb + "," + this.L.getGUID() + "," + sFGUIDArray[i2].getObjectSpaceGUID() + ")" : string + ",(" + hip.bba + "," + hip.bbb + "," + this.L.getGUID() + "," + sFGUIDArray[i2].getObjectSpaceGUID() + ")";
            if ((i2 + 1) % 10 != 0) continue;
            ++this.jJL;
            this.a(string, null, false);
            string = null;
        }
        if (string != null) {
            ++this.jJL;
            this.a(string, null, false);
            string = null;
        }
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            this.ml = "Got error code " + hsy2.getErrorCode() + " for ClanGUID " + this.L;
            dkh.c(5, "SFPersistenceWorkerUpdateClanBanList", "handleQueryResults: " + this.ml);
        }
        --this.jJL;
        if (this.jJL == 0) {
            this.pI(this.ml);
        }
    }
}

