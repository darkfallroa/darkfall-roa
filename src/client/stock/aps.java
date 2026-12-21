// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;

public class aps
extends amu {
    private int aol = 0;
    private int dfe = 0;
    private int fuv;

    public aps() {
        super(SFPersistenceWorkerType.DELETE_CHARACTER_IN_DB);
    }

    public void aaw(int n, int n2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerDeleteCharacterFromDB", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.aol = n;
        this.dfe = n2;
    }

    @Override
    protected void bmk() {
        this.fuv = -1;
    }

    @Override
    protected void bmj() {
        if (this.aol <= 0) {
            this.adx("Invalid AccountID " + this.aol);
            return;
        }
        if (this.dfe <= 0) {
            this.adx("Invalid CharacterID " + this.dfe);
            return;
        }
        String string = "delete from login_characters where GameID=" + SFDarkfallConfig.abkw + " and WorldID=" + SFDarkfallConfig.abkx + " and AccountID=" + this.aol + " and CharacterID=" + this.dfe;
        this.aaa(string, null, false);
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            this.adx("SQL Error " + noo2.lrj());
            return;
        }
        this.fuv = noo2.sqm();
        this.adx(null);
    }

    public int bsh() {
        return this.fuv;
    }
}

