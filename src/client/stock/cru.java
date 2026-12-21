// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class cru
extends crq {
    private cqp qxp = null;
    private bsm qxq = null;
    private crt qzh = null;
    private cgi qxr = null;
    private dqd kwe;
    private cki qvw = new cki(true);
    private SFCityServer$InvulnerableState qzi = SFCityServer$InvulnerableState.Active;

    public cru() {
        super(true);
        this.qxq = new bsm(this);
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.qxq.abe(sFGameTime);
        if (this.qzh != null) {
            this.qzh.doTick(sFGameTime);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            switch (sFMessageBase.kor()) {
                case 19460: {
                    this.aaa((eqn)sFMessageBase, true);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    public boolean aaa(eqn eqn2, boolean bl) {
        if (!bl) {
            eqo eqo2 = (eqo)this.MessageDelegator.aap(19461, this.getGUID(), eqn2.aej());
            this.MessageDelegator.aab(eqn2, eqo2);
            this.MessageDelegator.abd(eqo2);
            return false;
        }
        if (this.qzh == null) {
            eqo eqo3 = (eqo)this.MessageDelegator.aap(19461, this.getGUID(), eqn2.aej());
            this.MessageDelegator.aab(eqn2, eqo3);
            this.MessageDelegator.abd(eqo3);
            return false;
        }
        this.qzh.aaa(eqn2);
        return true;
    }

    public void bow(SFGUID sFGUID) {
        if (this.qzh != null) {
            this.qzh.bow(sFGUID);
        }
    }

    public cqp gxa() {
        return this.qxp;
    }

    public void aaa(cqp cqp2) {
        this.qxp = cqp2;
    }

    @Override
    public void aaf(afu afu2) {
        if (this.qxp != null && !this.qxp.aab(this, afu2)) {
            return;
        }
        if (afu2.getType() == 352) {
            bsc bsc2 = (bsc)this.qxq.exz();
            if (bsc2 != null) {
                this.qxq.aaa(5, bsc2);
            }
            if (this.qxp != null) {
                this.qxp.aad(this);
            }
        }
        super.aaf(afu2);
    }

    @Override
    public void aad(afu afu2, float f) {
        super.aad(afu2, f);
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        if (this.qvu == null) {
            return;
        }
        assert (this.qvu != null);
        this.gyc();
        if (this.qvu != null) {
            this.qvw.setMessageDelegator(this.MessageDelegator);
            this.qvw.aad(this.gdz());
            this.qvw.aae("AttachPoint_Structure Kill 01", 20, this.qvu.com());
        }
    }

    private void gyc() {
        if (!this.qvu.cok()) {
            return;
        }
        bbg bbg2 = (bbg)SFGamelogicInfo.sdq().get(this.getResourceType());
        if (bbg2 == null) {
            assert (false);
            return;
        }
        this.qzh = new crt();
        this.qzh.awm(this.getGUID());
        this.qzh.setMessageDelegator(this.MessageDelegator);
        this.qzh.aaa(bbg2);
        this.qzh.aab(this.kwe);
        this.gyd();
    }

    public void aai(dqd dqd2) {
        this.kwe = dqd2;
    }

    public void aac(SFCityServer$InvulnerableState sFCityServer$InvulnerableState) {
        this.qzi = sFCityServer$InvulnerableState;
        this.gyd();
    }

    private void gyd() {
        if (this.qzh != null) {
            this.qzh.aab(this.qzi);
        }
    }

    public void gxe() {
        this.gwm();
    }

    public cgi gxd() {
        return this.qxr;
    }

    public void aaa(cgi cgi2) {
        this.qxr = cgi2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qvw != null) {
            this.qvw.cleanUp();
            this.qvw = null;
        }
    }
}

