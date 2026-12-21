// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class bha
extends cgf
implements cgj {
    private boolean aih = true;
    private bhd jkh = new bhd();
    private bhe jki = new bhe();
    private bhf jkj = new bhf();
    private bhh jkk = new bhh();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.jkh != null) {
            this.MessageDelegator.aoi(this.jkh.getGUID());
        }
        if (this.jki != null) {
            this.MessageDelegator.aoi(this.jki.getGUID());
        }
        if (this.jkj != null) {
            this.MessageDelegator.aoi(this.jkj.getGUID());
        }
        if (this.jkk != null) {
            this.MessageDelegator.aoi(this.jkk.getGUID());
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            this.aih = false;
            this.dqv();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2576: {
                this.aaa((fpm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void dqu() {
        bhb bhb2 = new bhb();
        fpm fpm2 = (fpm)this.MessageDelegator.aap(2576, this.getGUID(), net.bpct);
        fpm2.ahxk = bhb2;
        this.MessageDelegator.abd(fpm2);
    }

    private void aaa(fpm fpm2) {
        if (fpm2.ahxk == null) {
            return;
        }
        bhb bhb2 = fpm2.ahxk;
        this.jkh.aaa(bhb2);
        this.jki.aaa(bhb2);
        this.jkj.aaa(bhb2);
        this.jkk.aaa(bhb2);
    }

    private void dqv() {
        this.jkh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.jkh);
        this.jki.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.jki);
        this.jkj.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.jkj);
        this.jkk.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.jkk);
    }
}

