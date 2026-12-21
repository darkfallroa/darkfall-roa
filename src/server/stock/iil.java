// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class iil
extends etv {
    private int M = 0;

    public iil() {
        super(SFPersistenceWorkerType.UPDATE_ACTIVE_QUESTS);
    }

    public void gW(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerUpdateActiveQuests", "setCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.M = n2;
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
        String string = "DELETE FROM player_active_quests WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND CharacterID=" + this.M + " AND ScheduledForRemoval=" + 1;
        this.a(string, null, false);
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            String string = "Error code " + hsy2.getErrorCode() + " for character " + this.M;
            dkh.c(5, "SFPersistenceWorkerUpdateActiveQuests", "handleQueryResults: " + string);
            this.pI(string);
        } else {
            this.pI(null);
        }
    }
}

