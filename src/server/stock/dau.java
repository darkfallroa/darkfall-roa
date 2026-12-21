// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class dau
extends etv {
    private jis gT;

    public dau() {
        super(SFPersistenceWorkerType.UPDATE_NOOB_PROTECTION_TIME);
    }

    public void a(jis jis2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerUpdateNoobProtectionTime", "setPSO: Can't set PSO while working");
            assert (false);
            return;
        }
        this.gT = jis2;
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.gT == null) {
            this.pI("PSO is null");
            return;
        }
        this.a("UPDATE User set RemainingProtectionTime=" + (int)this.gT.bRG() + " WHERE login='" + eml.ic(this.gT.getUserName()) + "'", null);
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            String string = "Error " + hsy2.getErrorCode() + " updating character " + this.gT.getGUID().getObjectSpaceGUID() + " noob protection time";
            dkh.c(5, "SFPersistenceWorkerUpdateNoobProtectionTime", "handleQueryResults: " + string);
            this.pI(string);
            assert (false);
            return;
        }
        this.pI(null);
    }
}

