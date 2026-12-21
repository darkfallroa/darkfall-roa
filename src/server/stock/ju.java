// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class ju
extends liu {
    private est pv;

    @Override
    public void initialize() {
        super.initialize();
        this.pv = (est)this.c(new est());
    }

    @Override
    public void cleanUp() {
        this.b(this.pv);
        super.cleanUp();
    }

    public ju() {
        super(SFPersistenceWorkerType.SAVE_GLOBALLOOT);
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        this.pI(bl2 ? "Child Error" : null);
    }

    @Override
    protected void y() {
        this.pv.c(bvd.cWq);
        this.d(this.pv);
    }

    @Override
    protected void x() {
    }
}

