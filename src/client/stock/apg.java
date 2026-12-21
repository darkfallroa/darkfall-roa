// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class apg
extends amn {
    private apb fuc;

    public apg() {
        super(SFPersistenceWorkerType.SAVE_ALL_CITIES);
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
    protected void aaa(amt amt2, boolean bl) {
        this.adx(bl ? "Child Error" : null);
    }

    @Override
    protected void bmk() {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void bmj() {
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.getGUID(), net.bpcc);
        this.MessageDelegator.abc(ewp2);
    }

    private void aaa(ewq ewq2) {
        if (ewq2.aght == null || ewq2.aght.length == 0) {
            this.adx(null);
            return;
        }
        this.fuc.ajd(5);
        this.fuc.aab(ewq2.aght);
        this.aaa(this.fuc);
    }
}

