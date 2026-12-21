// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class aqj
extends amu {
    private int fwy;
    private mcw fwz;
    private int dfe = 0;
    private String fte;

    public aqj() {
        super(SFPersistenceWorkerType.UPDATE_CHARACTER_IGNORES);
    }

    public void aaa(mcw mcw2, int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdateCharacterIgnores", "setStoragePSOAndCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.fwz = mcw2;
        this.dfe = n;
    }

    @Override
    protected void bmk() {
        this.fwy = 0;
        this.fte = null;
    }

    @Override
    protected void bmj() {
        if (this.dfe <= 0) {
            this.adx("CharacterID is invalid");
            return;
        }
        if (this.fwz == null) {
            this.adx("StoragePSO is null");
            return;
        }
        String string = "DELETE FROM player_ignore_list WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + this.dfe;
        this.aaa(string, null, false);
        ++this.fwy;
        SFGUID[] sFGUIDArray = this.fwz.qsq();
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            return;
        }
        string = null;
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            string = string == null ? "INSERT INTO player_ignore_list(`GameID`,`WorldID`,`CharacterID`,`TargetCharacterID`) VALUES (" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dfe + "," + sFGUIDArray[i].getObjectSpaceGUID() + ")" : string + ",(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dfe + "," + sFGUIDArray[i].getObjectSpaceGUID() + ")";
            if ((i + 1) % 10 != 0) continue;
            ++this.fwy;
            this.aaa(string, null, false);
            string = null;
        }
        if (string != null) {
            ++this.fwy;
            this.aaa(string, null, false);
            string = null;
        }
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            this.fte = "Got error code " + noo2.lrj() + " for character " + this.dfe;
            nhv.aav(5, "SFPersistenceWorkerUpdateCharacterIgnores", "handleQueryResults: " + this.fte);
        }
        --this.fwy;
        if (this.fwy == 0) {
            this.adx(this.fte);
        }
    }
}

