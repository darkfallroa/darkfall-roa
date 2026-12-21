// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class aqm
extends amu {
    private aiq aop;

    public aqm() {
        super(SFPersistenceWorkerType.UPDATE_NOOB_PROTECTION_TIME);
    }

    public void aaa(aiq aiq2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdateNoobProtectionTime", "setPSO: Can't set PSO while working");
            assert (false);
            return;
        }
        this.aop = aiq2;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.aop == null) {
            this.adx("PSO is null");
            return;
        }
        this.aaa("UPDATE User set RemainingProtectionTime=" + (int)this.aop.bam() + " WHERE login='" + dzm.atb(this.aop.azv()) + "'", null);
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            String string = "Error " + noo2.lrj() + " updating character " + this.aop.getGUID().getObjectSpaceGUID() + " noob protection time";
            nhv.aav(5, "SFPersistenceWorkerUpdateNoobProtectionTime", "handleQueryResults: " + string);
            this.adx(string);
            assert (false);
            return;
        }
        this.adx(null);
    }
}

