// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFSubscriptionConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ajx
extends cgf
implements cgj {
    private static final double ehl = 1.0;
    private final ako ehm;
    private Map ehn = ner.rzk();
    private nge eho = new nge(SFSubscriptionConstants.ejy);

    public ajx(ako ako2) {
        this.ehm = ako2;
    }

    public void aep(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.ehn.containsKey(sFGUID)) {
            return;
        }
        ajy ajy2 = new ajy(this, sFGUID);
        this.ehn.put(ajy2.ehq, ajy2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ehn.isEmpty()) {
            return;
        }
        for (ajy ajy2 : this.ehn.values()) {
            if (ajy2.ehr == null || ajy2.ehs + 1.0 >= sFGameTime.TotalTime) continue;
            this.eho.aab(ajy2.ehq, ajy2.ehr.gav());
            ajy2.ehs = sFGameTime.TotalTime + 1.0;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11056: {
                this.aaa((gzo)sFMessageBase);
                break;
            }
            case 13060: {
                this.aaa((gsi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aeq(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        ajy ajy2 = (ajy)this.ehn.remove(sFGUID);
        if (ajy2 == null) {
            return;
        }
        if (ajy2.ehr != null) {
            this.eho.remove(ajy2.ehq);
        }
    }

    private void aaa(gsi gsi2) {
        if (gsi2.hjp == null) {
            return;
        }
        if (gsi2.ajth == null) {
            return;
        }
        SFGUID sFGUID = gsi2.ajth.IgnoreSubscriberGUID;
        SFVector3 sFVector3 = gsi2.ajth.TargetPosition;
        ArrayList arrayList = ner.rzj();
        this.eho.aaa(sFVector3, arrayList);
        if (arrayList == null) {
            return;
        }
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID2 = (SFGUID)arrayList.get(i);
            ajy ajy2 = (ajy)this.ehn.get(sFGUID2);
            if (ajy2.ehr == null) {
                assert (false);
                continue;
            }
            if (sFGUID != null && sFGUID.equals(ajy2.ehq)) continue;
            SFGUID sFGUID3 = net.aal(net.bpfw, ajy2.ehq.getNodeID(), ajy2.ehr.getGUID().getObjectSpaceGUID());
            this.aaa(sFGUID3, gsi2.hjp, gsi2.ajth);
        }
    }

    private void aaa(gzo gzo2) {
        akh akh2 = this.ehm.ekv.aff(gzo2.aej().getOSGUID());
        if (akh2 == null) {
            return;
        }
        if (!(akh2 instanceof ake)) {
            return;
        }
        ajy ajy2 = (ajy)this.ehn.get(akh2.eja);
        if (ajy2 == null) {
            return;
        }
        if (gzo2.aadk) {
            assert (ajy2.ehr == null);
            ajy2.ehr = (cjt)this.MessageDelegator.kbw().kbs().aad(gzo2.aej());
            this.eho.aaa(ajy2.ehq, ajy2.ehr.gav());
        } else {
            assert (ajy2.ehr != null);
            ajy2.ehr = null;
            this.eho.remove(ajy2.ehq);
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFSpecialEffectConfig sFSpecialEffectConfig) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFSpecialEffectConfig != null);
        gsl gsl2 = (gsl)this.MessageDelegator.aap(13062, this.GUID, sFGUID);
        gsl2.hjp = sFGUID2;
        gsl2.ajth = sFSpecialEffectConfig;
        this.MessageDelegator.abd(gsl2);
    }
}

