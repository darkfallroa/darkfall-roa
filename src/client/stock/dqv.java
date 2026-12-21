// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class dqv
extends dqt {
    private Map ywd = ner.rzk();
    private Map ywe = ner.rzk();
    private Map ywf = ner.rzk();
    private Map ywg = ner.rzk();
    private int jnd = 1;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24577: {
                this.aaa((hbh)sFMessageBase);
                break;
            }
            case 24586: {
                this.aaa((haz)sFMessageBase);
                break;
            }
            case 24579: {
                this.aaa((hbl)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hbh hbh2) {
        assert (hbh2.lqm() > 0);
        if (hbh2.lqq() != null) assert (hbh2.lqn());
        this.ywf.put(new Integer(this.jnd), hbh2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = hbh2.lqq() == null ? this.GUID : hbh2.lqq();
        gnx2.ResourceType = hbh2.lqm();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(haz haz2) {
        this.ywg.put(new Integer(this.jnd), haz2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = this.GUID;
        gnx2.ResourceType = haz2.ResourceType;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(haz haz2, gny gny2) {
        if (gny2.ajmn == null || !(gny2.ajmn instanceof cxn)) {
            this.aaa(haz2, (cxn)null);
            return;
        }
        cxn cxn2 = (cxn)gny2.ajmn;
        cxn2.aaa(haz2.sjp, haz2.sjq, haz2.sjr);
        this.aaa(cxn2, haz2);
        cxn2.hot();
        this.aaa(haz2, cxn2);
    }

    private void aaa(cxn cxn2, haz haz2) {
        cjc cjc2 = cxn2.gwc();
        cxn2.aae(cjc2);
        cjc2.ado(haz2.Position);
        cjc2.aag(haz2.Rotation);
        cxn2.gdz().ado(haz2.Position);
        cxn2.gdz().aag(haz2.Rotation);
        this.MessageDelegator.aaa(cxn2);
        cxn2.gxe();
        this.ywd.put(cxn2.getGUID(), cxn2);
    }

    private void aaa(haz haz2, cxn cxn2) {
        hbi hbi2 = (hbi)this.MessageDelegator.aap(24578, this.getGUID(), haz2.aej());
        this.MessageDelegator.aab(haz2, hbi2);
        if (cxn2 != null) {
            hbi2.bjg(cxn2.getGUID());
            hbi2.aae(cxn2);
        } else {
            hbi2.bjg(null);
            hbi2.aae(null);
        }
        this.MessageDelegator.abd(hbi2);
    }

    private void aaa(hbl hbl2) {
        assert (hbl2.lqu() != null);
        cxr cxr2 = null;
        if (hbl2.akfz) {
            cxr2 = (cxr)this.ywe.remove(hbl2.lqu());
            if (cxr2 == null) {
                assert (false);
                return;
            }
        } else {
            cxr2 = (cxr)this.ywd.remove(hbl2.lqu());
            if (cxr2 == null) {
                assert (false);
                return;
            }
            this.MessageDelegator.aoi(cxr2.getGUID());
        }
    }

    private void aaa(gny gny2) {
        haz haz2 = (haz)this.ywg.remove(gny2.hqo());
        if (haz2 != null) {
            this.aaa(haz2, gny2);
            return;
        }
        hbh hbh2 = (hbh)this.ywf.remove(gny2.hqo());
        if (hbh2 == null) {
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            if (hbh2.lqn()) {
                this.aaa(hbh2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cxr);
        cxr cxr2 = (cxr)gny2.ajmn;
        this.aaa(cxr2, hbh2);
        if (hbh2.lqn()) {
            this.aaa(hbh2, cxr2);
        }
    }

    private void aaa(hbh hbh2, cxr cxr2) {
        hbi hbi2 = (hbi)this.MessageDelegator.aap(24578, this.getGUID(), hbh2.aej());
        this.MessageDelegator.aab(hbh2, hbi2);
        if (cxr2 != null) {
            hbi2.bjg(cxr2.getGUID());
            hbi2.aae(cxr2);
        } else {
            hbi2.bjg(null);
            hbi2.aae(null);
        }
        this.MessageDelegator.abd(hbi2);
    }

    private void aaa(cxr cxr2, hbh hbh2) {
        cjc cjc2 = cxr2.gwc();
        cxr2.aae(cjc2);
        cjc2.ado(hbh2.lqo());
        cjc2.aag(hbh2.lqp());
        cxr2.gdz().ado(hbh2.lqo());
        cxr2.gdz().aag(hbh2.lqp());
        if (hbh2.lqq() == null) {
            this.MessageDelegator.aaa(cxr2);
            cxr2.gxe();
            this.ywd.put(cxr2.getGUID(), cxr2);
        } else {
            this.ywe.put(cxr2.getGUID(), cxr2);
        }
    }
}

