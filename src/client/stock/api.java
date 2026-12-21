// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class api
extends amn {
    private apb fuc;

    public api() {
        super(SFPersistenceWorkerType.SAVE_ALL_FORTRESSES);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fuc = (apb)this.aaj(new apb());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fuc);
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24850: {
                this.aaa((fnf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        this.adx(bl ? "Child Error" : null);
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        fne fne2 = (fne)this.MessageDelegator.aap(24849, this.getGUID(), net.bpat);
        this.MessageDelegator.abc(fne2);
    }

    private void aaa(fnf fnf2) {
        if (fnf2.fux == null || fnf2.fux.length == 0) {
            this.adx(null);
            return;
        }
        this.fuc.ajd(5);
        this.fuc.aab(fnf2.fux);
        this.aaa(this.fuc);
    }
}

