// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class efd
extends liu {
    private gvy aeu;

    public efd() {
        super(SFPersistenceWorkerType.SAVE_ALL_PLAYER_VILLAGES);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24326: {
                this.a((dus)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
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
    protected void a(jqk jqk2, boolean bl2) {
        this.pI(bl2 ? "Child Error" : null);
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        fit fit2 = (fit)this.MessageDelegator.a(24325, this.getGUID(), bvd.cWL);
        this.MessageDelegator.d(fit2);
    }

    private final void a(dus dus2) {
        if (dus2.eHk.length == 0) {
            this.pI(null);
            return;
        }
        this.aeu.l(dus2.eHk);
        this.aeu.xJ(5);
        this.d(this.aeu);
    }
}

