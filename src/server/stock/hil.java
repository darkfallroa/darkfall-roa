// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class hil
extends liu {
    private int M;
    private int KM;

    public hil() {
        super(SFPersistenceWorkerType.EXPORT_ONE_CHARACTER);
    }

    public final void zk(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerExportOneCharacter", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.M = n2;
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7204: {
                this.b((kgw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void x() {
        this.KM = 0;
    }

    @Override
    protected void y() {
        ein ein2 = (ein)this.MessageDelegator.a(7203, this.getGUID(), bvd.cEh);
        ein2.M = this.M;
        this.MessageDelegator.d(ein2);
    }

    private final void b(kgw kgw2) {
        this.KM = kgw2.KM;
        this.pI(kgw2.ml);
    }

    public int IB() {
        return this.M;
    }

    public int anv() {
        return this.KM;
    }
}

