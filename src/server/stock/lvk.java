// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class lvk
extends liu {
    private gvy aeu;

    public lvk() {
        super(SFPersistenceWorkerType.SAVE_ALL_CITIES);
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
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18738: {
                this.a((efm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void y() {
        ax ax2 = (ax)this.MessageDelegator.a(18737, this.getGUID(), bvd.cXs);
        this.MessageDelegator.d(ax2);
    }

    private void a(efm efm2) {
        if (efm2.fiC == null || efm2.fiC.length == 0) {
            this.pI(null);
            return;
        }
        this.aeu.xJ(5);
        this.aeu.l(efm2.fiC);
        this.d(this.aeu);
    }
}

