// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class cwj
extends cwi {
    protected ckg qvx = null;
    protected gdl saq = null;

    public cwj() {
        super(false);
    }

    @Override
    public void cleanUp() {
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qvx != null) {
            this.qvx.doTick(sFGameTime);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1038: {
                this.aaa((gdl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        if (this.saq != null) {
            this.aab(this.saq);
            this.saq = null;
        }
    }

    private void aaa(gdl gdl2) {
        if (this.gdz() == null) {
            this.saq = gdl2;
            return;
        }
        this.aab(gdl2);
    }

    private void aab(gdl gdl2) {
        assert (this.gdz() != null);
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = new ckg();
        this.qvx.ams(false);
        this.qvx.amt(false);
        this.qvx.aad(this.gdz());
        this.qvx.setMessageDelegator(this.MessageDelegator);
        this.qvx.aeh(gdl2.Duration);
        this.qvx.adw(gdl2.StartPosition);
        this.qvx.aan(gdl2.aivs);
        this.qvx.ady(gdl2.EndPosition);
        this.qvx.aao(gdl2.aivt);
        this.qvx.setStartTime(gdl2.StartTime);
        this.qvx.initialize();
    }
}

