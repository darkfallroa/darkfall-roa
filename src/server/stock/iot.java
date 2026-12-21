// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class iot
extends liu {
    private est jaQ;
    private est jaR;
    private est jaS;
    private boolean ba;

    public iot() {
        super(SFPersistenceWorkerType.SAVE_ALL_SPAWNABLES);
    }

    @Override
    public void initialize() {
        this.jaQ = (est)this.c(new est());
        this.jaR = (est)this.c(new est());
        this.jaS = (est)this.c(new est());
    }

    @Override
    public void cleanUp() {
        this.b(this.jaQ);
        this.b(this.jaR);
        this.b(this.jaS);
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        }
        if (this.jaQ.bTA() || this.jaR.bTA() || this.jaS.bTA()) {
            return;
        }
        this.pI(this.ba ? "Child Error" : null);
    }

    @Override
    protected void x() {
        this.ba = false;
    }

    @Override
    protected void y() {
        this.jaQ.c(bvd.cWy);
        this.jaR.c(bvd.cWt);
        this.jaS.c(bvd.cWx);
        this.d(this.jaQ);
        this.d(this.jaR);
        this.d(this.jaS);
    }
}

