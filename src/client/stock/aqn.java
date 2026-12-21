// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;

public class aqn
extends amu {
    private mcw fwz;
    private int dfe = 0;
    private double fxh = 0.0;

    public aqn() {
        super(SFPersistenceWorkerType.UPDATE_PLAYER_INFO_TABLE);
    }

    public void aaa(mcw mcw2, int n, double d) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdatePlayerInfoTable", "setStoragePSOAndCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.fwz = mcw2;
        this.dfe = n;
        this.fxh = d;
    }

    @Override
    protected void bmk() {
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
        long l = this.fwz.auz() == null ? 0L : this.fwz.auz().getGUID();
        String string = dzm.atb(this.fwz.awc() == null ? "" : this.fwz.awc());
        String string2 = "INSERT INTO player_info(GameID, WorldID, CharacterID, Alignment, ClanGUID, ClanName, Rank, LastTimePrayed, TimestampMaxAlignment, FreeCapitalRecalls, LastCapitalRecall, CapitalRecallCooldown) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + this.dfe + ", " + this.fwz.aqf() + ", " + l + ", '" + string + "', " + this.fwz.ava() + "," + this.fxh + "," + this.fwz.awp() + "," + this.fwz.ayy() + "," + this.fwz.ayz() + "," + this.fwz.azc() + ") ON DUPLICATE KEY UPDATE ClanGUID=" + l + ", ClanName = '" + string + "', Alignment=" + this.fwz.aqf() + ", Rank=" + this.fwz.ava() + ", LastTimePrayed=" + this.fxh + ", TimestampMaxAlignment=" + this.fwz.awp() + ", FreeCapitalRecalls=" + this.fwz.ayy() + ", LastCapitalRecall=" + this.fwz.ayz() + ", CapitalRecallCooldown=" + this.fwz.azc();
        this.aaa(string2, null, false);
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            String string = "Error code " + noo2.lrj() + " for character " + this.dfe;
            nhv.aav(5, "SFPersistenceWorkerUpdatePlayerInfoTable", "handleQueryResults: " + string);
            this.adx(string);
        } else {
            this.adx(null);
        }
    }
}

