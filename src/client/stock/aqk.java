// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class aqk
extends amu {
    private int fxb;
    private mbq fxc;
    private SFGUID esz = null;
    private String fte;

    public aqk() {
        super(SFPersistenceWorkerType.UPDATE_CLAN_BAN_LIST);
    }

    public void aab(mbq mbq2, SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdateClanBanList", "setStoragePSOAndCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.fxc = mbq2;
        this.esz = sFGUID;
    }

    @Override
    protected void bmk() {
        this.fxb = 0;
        this.fte = null;
    }

    @Override
    protected void bmj() {
        if (this.esz == null) {
            this.adx("ClanGUID is invalid");
            return;
        }
        if (this.fxc == null) {
            this.adx("StorageClan is null");
            return;
        }
        String string = "DELETE FROM clan_banned_list WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID=" + this.esz.getGUID();
        this.aaa(string, null, false);
        ++this.fxb;
        SFGUID[] sFGUIDArray = this.fxc.bjbt;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            return;
        }
        string = null;
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            string = string == null ? "INSERT INTO clan_banned_list(`GameID`,`WorldID`,`ClanGUID`,`CharacterID`) VALUES (" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.esz.getGUID() + "," + sFGUIDArray[i].getObjectSpaceGUID() + ")" : string + ",(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.esz.getGUID() + "," + sFGUIDArray[i].getObjectSpaceGUID() + ")";
            if ((i + 1) % 10 != 0) continue;
            ++this.fxb;
            this.aaa(string, null, false);
            string = null;
        }
        if (string != null) {
            ++this.fxb;
            this.aaa(string, null, false);
            string = null;
        }
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            this.fte = "Got error code " + noo2.lrj() + " for ClanGUID " + String.valueOf(this.esz);
            nhv.aav(5, "SFPersistenceWorkerUpdateClanBanList", "handleQueryResults: " + this.fte);
        }
        --this.fxb;
        if (this.fxb == 0) {
            this.adx(this.fte);
        }
    }
}

