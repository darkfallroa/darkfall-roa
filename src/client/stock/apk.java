// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class apk
extends amn {
    private apb fuc;

    public apk() {
        super(SFPersistenceWorkerType.SAVE_ALL_PLAYER_VILLAGES);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24326: {
                this.aaa((gkz)sFMessageBase);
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
    protected void bmj() {
        gky gky2 = (gky)this.MessageDelegator.aap(24325, this.getGUID(), net.bpar);
        this.MessageDelegator.abc(gky2);
    }

    private final void aaa(gkz gkz2) {
        if (gkz2.ajgm.length == 0) {
            this.adx(null);
            return;
        }
        this.fuc.aab(gkz2.ajgm);
        this.fuc.ajd(5);
        this.aaa(this.fuc);
    }
}

