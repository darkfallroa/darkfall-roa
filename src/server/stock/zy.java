// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class zy
extends etv {
    private kro abs;
    private int M = 0;
    private double cJy = 0.0;

    public zy() {
        super(SFPersistenceWorkerType.UPDATE_PLAYER_INFO_TABLE);
    }

    public void a(kro kro2, int n2, double d2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerUpdatePlayerInfoTable", "setStoragePSOAndCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.abs = kro2;
        this.M = n2;
        this.cJy = d2;
    }

    @Override
    protected void x() {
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
        long l2 = this.abs.nu() == null ? 0L : this.abs.nu().getGUID();
        String string = eml.ic(this.abs.oP() == null ? "" : this.abs.oP());
        String string2 = "INSERT INTO player_info(GameID, WorldID, CharacterID, Alignment, ClanGUID, ClanName, Rank, LastTimePrayed) VALUES(" + hip.bba + ", " + hip.bbb + ", " + this.M + ", " + this.abs.getAlignment() + ", " + l2 + ", " + "'" + string + "', " + this.abs.cfx() + "," + this.cJy + ") ON DUPLICATE KEY UPDATE ClanGUID=" + l2 + ", ClanName = '" + string + "', Alignment=" + this.abs.getAlignment() + ", Rank=" + this.abs.cfx() + ", LastTimePrayed=" + this.cJy;
        this.a(string2, null, false);
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            String string = "Error code " + hsy2.getErrorCode() + " for character " + this.M;
            dkh.c(5, "SFPersistenceWorkerUpdatePlayerInfoTable", "handleQueryResults: " + string);
            this.pI(string);
        } else {
            this.pI(null);
        }
    }
}

