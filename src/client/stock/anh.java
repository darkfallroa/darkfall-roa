// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class anh
extends amn {
    private int dfe;
    private int fjt;

    public anh() {
        super(SFPersistenceWorkerType.EXPORT_ONE_CHARACTER);
    }

    public final void aiw(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerExportOneCharacter", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.dfe = n;
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7204: {
                this.aaa((ghi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void bmk() {
        this.fjt = 0;
    }

    @Override
    protected void bmj() {
        ghh ghh2 = (ghh)this.MessageDelegator.aap(7203, this.getGUID(), net.tzr);
        ghh2.dfe = this.dfe;
        this.MessageDelegator.abc(ghh2);
    }

    private final void aaa(ghi ghi2) {
        this.fjt = ghi2.fjt;
        this.adx(ghi2.fte);
    }

    public int bnx() {
        return this.dfe;
    }

    public int bny() {
        return this.fjt;
    }
}

