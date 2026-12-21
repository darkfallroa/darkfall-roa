// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cxh
extends cxe
implements cgj {
    private ckg shj;
    private gdl shk;
    private nkj shl;

    @Override
    public void cleanUp() {
        if (this.shj != null) {
            this.shj.cleanUp();
        }
        if (this.gdz() != null) {
            this.gdz().ama(false);
            this.gdz().amb(false);
        }
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.shj != null) {
            this.shj.doTick(sFGameTime);
            if (this.shj.gdx()) {
                this.hnu();
                this.shj = null;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1038: {
                this.aac((gdl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void gwm() {
        this.gdz().ama(false);
        this.gdz().amb(false);
        if (this.shk != null) {
            this.aab(this.shk);
            this.shk = null;
        }
    }

    private void aac(gdl gdl2) {
        if (this.gdz() == null) {
            this.shk = gdl2;
            return;
        }
        this.aab(gdl2);
    }

    private void aab(gdl gdl2) {
        assert (this.gdz() != null);
        if (this.shj != null) {
            this.shj.cleanUp();
        }
        this.shj = new ckg();
        this.shj.ams(false);
        this.shj.amt(false);
        this.shj.aad(this.gdz());
        this.shj.setMessageDelegator(this.MessageDelegator);
        this.shj.aeh(gdl2.Duration);
        this.shj.adw(gdl2.StartPosition);
        this.shj.aan(gdl2.aivs);
        this.shj.adx(gdl2.pqb);
        this.shj.ady(gdl2.EndPosition);
        this.shj.aao(gdl2.aivt);
        this.shj.setStartTime(gdl2.StartTime);
        this.shj.initialize();
    }

    private void hnu() {
        if (this.gdz() == null) {
            return;
        }
        SFGUID sFGUID = net.bpfw;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.ago("se_pe_itemimpact1");
        gsk2.TargetObjectGUID = this.gwd();
        gsk2.TargetPosition = this.gdz().gaw();
        gsk2.IgnoreSubscriberGUID = null;
        this.MessageDelegator.abd(gsk2);
    }
}

