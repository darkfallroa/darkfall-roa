// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class cqy
extends cqx {
    protected cki qvw = null;
    protected ckg qvx = null;
    protected gdl qvy = null;

    public cqy(boolean bl) {
        super(bl);
    }

    @Override
    public void cleanUp() {
        if (this.qvw != null) {
            this.qvw.cleanUp();
        }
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
    public void aad(afu afu2, float f) {
        if (afu2.getType() == 352) {
            this.aag(afu2);
        }
        super.aad(afu2, f);
    }

    private void aag(afu afu2) {
        if (this.qvw != null) {
            float f = this.gvx().adc(352);
            this.qvw.aab(afu2, f);
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        assert (this.qvu != null);
        if (this.qvw != null) {
            this.qvw.setMessageDelegator(this.MessageDelegator);
            this.qvw.aad(this.gdz());
            this.qvw.aaf("AttachPoint_Structure Damage 01", 20, (Integer)this.qvu.col().get(0));
        }
        if (this.qvy != null) {
            this.aab(this.qvy);
            this.qvy = null;
        }
        float f = this.gvx().adc(352);
        afu afu2 = this.gvx().adb(352);
        if (afu2 != null) {
            this.qvw.aab(afu2, f);
        }
    }

    private void aaa(gdl gdl2) {
        if (this.gdz() == null) {
            this.qvy = gdl2;
            return;
        }
        this.aab(gdl2);
    }

    private void aab(gdl gdl2) {
        assert (this.gdz() != null);
        assert (this.qvu != null);
        int n = -1;
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        if (gdl2.EndPosition.y > gdl2.StartPosition.y) {
            n = this.qvu.coq();
            n2 = this.qvu.cot();
            n3 = this.qvu.coo();
            n4 = this.qvu.cou();
        } else {
            n = this.qvu.cop();
            n2 = this.qvu.cos();
            n3 = this.qvu.cox();
            n4 = this.qvu.cov();
        }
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
        this.qvx.aac(n, n2, n3, n4);
        this.qvx.aaa("AttachPoint_Structure Spawn 01", 20, "AttachPoint_Structure Big Spawn 01", 10);
        this.qvx.initialize();
    }
}

