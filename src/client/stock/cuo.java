// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cuo
extends cgf {
    final cuv roo;
    private SFGUID rop;

    public cuo(cuv cuv2) {
        this.roo = cuv2;
    }

    public void aac(afx afx2) {
        boolean bl = SFGamelogicInfo.sby().adz(afx2.aop(), SFResourceConstants.vfy);
        if (bl && this.rop == null) {
            this.bju(this.bjt(afx2.aop()));
        } else if (!bl && this.rop != null) {
            this.hff();
        }
    }

    private int bjt(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        return SFSpecialEffectConstants.arn(string);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hff();
    }

    public void gpw() {
        if (this.rop != null) {
            this.hff();
        }
    }

    private void bju(int n) {
        if (this.roo.gdz() == null) {
            nhv.acv("SFPlayerClientObeliskSpecialEffectManager", "startCarryingObeliskEffect(): No mesh object");
            return;
        }
        this.rop = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.rop;
        gsk2.TargetObjectGUID = this.roo.gdz().getGUID();
        gsk2.TargetPosition = this.roo.gdz().gav();
        this.MessageDelegator.abd(gsk2);
    }

    private void hff() {
        if (this.rop == null) {
            nhv.acv("SFPlayerClientObeliskSpecialEffectManager", "stopCarryingObeliskEffect(): No special effect GUID");
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.rop;
        this.MessageDelegator.abd(gsm2);
        this.rop = null;
    }
}

