// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class ler
extends etv {
    private int kWl;
    private kro abs;
    private int M = 0;
    private String ml;

    public ler() {
        super(SFPersistenceWorkerType.UPDATE_CHARACTER_IGNORES);
    }

    public void a(kro kro2, int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerUpdateCharacterIgnores", "setStoragePSOAndCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.abs = kro2;
        this.M = n2;
    }

    @Override
    protected void x() {
        this.kWl = 0;
        this.ml = null;
    }

    @Override
    protected void y() {
        if (this.M <= 0) {
            this.pI("CharacterID is invalid");
            return;
        }
        if (this.abs == null) {
            this.pI("StoragePSO is null");
            return;
        }
        String string = "DELETE FROM player_ignore_list WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND CharacterID=" + this.M;
        this.a(string, null, false);
        ++this.kWl;
        SFGUID[] sFGUIDArray = this.abs.cfw();
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            return;
        }
        string = null;
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            string = string == null ? "INSERT INTO player_ignore_list(`GameID`,`WorldID`,`CharacterID`,`TargetCharacterID`) VALUES (" + hip.bba + "," + hip.bbb + "," + this.M + "," + sFGUIDArray[i2].getObjectSpaceGUID() + ")" : string + ",(" + hip.bba + "," + hip.bbb + "," + this.M + "," + sFGUIDArray[i2].getObjectSpaceGUID() + ")";
            if ((i2 + 1) % 10 != 0) continue;
            ++this.kWl;
            this.a(string, null, false);
            string = null;
        }
        if (string != null) {
            ++this.kWl;
            this.a(string, null, false);
            string = null;
        }
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            this.ml = "Got error code " + hsy2.getErrorCode() + " for character " + this.M;
            dkh.c(5, "SFPersistenceWorkerUpdateCharacterIgnores", "handleQueryResults: " + this.ml);
        }
        --this.kWl;
        if (this.kWl == 0) {
            this.pI(this.ml);
        }
    }
}

