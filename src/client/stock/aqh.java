// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class aqh
extends amu {
    private String fws;
    private boolean fwt = false;
    private boolean fwu = false;
    private noo fwv;

    public aqh() {
        super(SFPersistenceWorkerType.SINGLE_QUERY);
    }

    public final void aaa(boolean bl, boolean bl2, String string) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerSingleQuery", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.fwt = bl;
        this.fwu = bl2;
        this.fws = string;
    }

    @Override
    protected void bmk() {
        this.fwv = null;
    }

    @Override
    protected void bmj() {
        if (this.fws == null) {
            this.adx("No SQL statement");
            return;
        }
        if (this.fwt) {
            this.aaa(this.fws, null);
        } else {
            this.aaa(this.fws, null, !this.fwu);
        }
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            this.adx("SQL Error " + noo2.lrj());
            return;
        }
        this.fwv = noo2;
        this.adx(null);
    }

    public noo bta() {
        return this.fwv;
    }
}

