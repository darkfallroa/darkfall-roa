// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class rel
extends amu {
    private aiq aop;

    public rel() {
        super(SFPersistenceWorkerType.UPDATE_BESTIARY);
    }

    public void aaa(aiq aiq2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdateBestiary", "setPSO: Can't set PSO while working");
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
        try {
            this.aop.vyj().hkh();
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPersistenceWorkerUpdateBestiary", "startWork() Bestiary save failed for " + String.valueOf(this.aop.getGUID()) + ": " + String.valueOf(throwable));
        }
        this.adx(null);
    }
}

