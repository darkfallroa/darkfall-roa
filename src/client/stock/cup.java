// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;

public class cup
extends cgf {
    final cuv roq;
    private SFGUID ror;

    public cup(cuv cuv2) {
        this.roq = cuv2;
    }

    public void aad(afs afs2) {
        if (afs2.aoa() && this.ror == null) {
            this.bjv(this.hfg());
        } else if (!afs2.aoa() && this.ror != null) {
            this.hfh();
        }
    }

    public void gpw() {
        if (this.ror != null) {
            this.hfh();
        }
    }

    private int hfg() {
        int n = SFDarkfallConstants.aar(this.roq.getResourceType());
        switch (n) {
            case 1: 
            case 3: 
            case 5: {
                return SFSpecialEffectConstants.ygd;
            }
        }
        return SFSpecialEffectConstants.yge;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hfh();
    }

    private void bjv(int n) {
        assert (this.ror == null);
        if (this.roq.gdz() == null) {
            return;
        }
        this.ror = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.ror;
        gsk2.TargetObjectGUID = this.roq.gdz().getGUID();
        gsk2.TargetPosition = this.roq.gdz().gav();
        this.MessageDelegator.abd(gsk2);
    }

    private void hfh() {
        if (this.ror == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.ror;
        this.MessageDelegator.abd(gsm2);
        this.ror = null;
    }
}

