// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class kqx
extends etv {
    private String aeO;
    private boolean kHC = false;
    private boolean kHD = false;
    private hsy kHE;

    public kqx() {
        super(SFPersistenceWorkerType.SINGLE_QUERY);
    }

    public final void a(boolean bl2, boolean bl3, String string) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerSingleQuery", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.kHC = bl2;
        this.kHD = bl3;
        this.aeO = string;
    }

    @Override
    protected void x() {
        this.kHE = null;
    }

    @Override
    protected void y() {
        if (this.aeO == null) {
            this.pI("No SQL statement");
            return;
        }
        if (this.kHC) {
            this.a(this.aeO, null);
        } else {
            this.a(this.aeO, null, !this.kHD);
        }
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            this.pI("SQL Error " + hsy2.getErrorCode());
            return;
        }
        this.kHE = hsy2;
        this.pI(null);
    }

    public hsy ceJ() {
        return this.kHE;
    }
}

