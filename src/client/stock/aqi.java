// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;

public class aqi
extends amu {
    private int dfe = 0;

    public aqi() {
        super(SFPersistenceWorkerType.UPDATE_ACTIVE_QUESTS);
    }

    public void aiv(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdateActiveQuests", "setCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.dfe = n;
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
        String string = "DELETE FROM player_active_quests WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + this.dfe + " AND ScheduledForRemoval=1";
        this.aaa(string, null, false);
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            String string = "Error code " + noo2.lrj() + " for character " + this.dfe;
            nhv.aav(5, "SFPersistenceWorkerUpdateActiveQuests", "handleQueryResults: " + string);
            this.adx(string);
        } else {
            this.adx(null);
        }
    }
}

