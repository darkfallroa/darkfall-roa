// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class abx
extends liu {
    private gvy aeu;

    public abx() {
        super(SFPersistenceWorkerType.SAVE_ALL_FORTRESSES);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aeu = (gvy)this.c(new gvy());
    }

    @Override
    public void cleanUp() {
        this.b(this.aeu);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24850: {
                this.a((bkj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        this.pI(bl2 ? "Child Error" : null);
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        drb drb2 = (drb)this.MessageDelegator.a(24849, this.getGUID(), bvd.cWN);
        this.MessageDelegator.d(drb2);
    }

    private void a(bkj bkj2) {
        if (bkj2.aCu == null || bkj2.aCu.length == 0) {
            this.pI(null);
            return;
        }
        this.aeu.xJ(5);
        this.aeu.l(bkj2.aCu);
        this.d(this.aeu);
    }
}

