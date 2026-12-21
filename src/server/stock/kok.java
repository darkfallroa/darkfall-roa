// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class kok
extends etv {
    private int gP = 0;
    private int M = 0;
    private int kFn;

    public kok() {
        super(SFPersistenceWorkerType.DELETE_CHARACTER_IN_DB);
    }

    public void bV(int n2, int n3) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerDeleteCharacterFromDB", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.gP = n2;
        this.M = n3;
    }

    @Override
    protected void x() {
        this.kFn = -1;
    }

    @Override
    protected void y() {
        if (this.gP <= 0) {
            this.pI("Invalid AccountID " + this.gP);
            return;
        }
        if (this.M <= 0) {
            this.pI("Invalid CharacterID " + this.M);
            return;
        }
        String string = "delete from login_characters where GameID=" + hip.bba + " and WorldID=" + hip.bbb + " and AccountID=" + this.gP + " and CharacterID=" + this.M;
        this.a(string, null, false);
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            this.pI("SQL Error " + hsy2.getErrorCode());
            return;
        }
        this.kFn = hsy2.bxc();
        this.pI(null);
    }

    public int cdo() {
        return this.kFn;
    }
}

