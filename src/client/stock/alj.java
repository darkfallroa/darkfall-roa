// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class alj
extends aqs {
    private boolean esh = false;
    private int esi = -1;
    private SFGUID esj = null;
    private List esk = null;
    private SFVector3 esl = null;
    public static final float esm = 10.0f;

    public alj(aiq aiq2) {
        super(aiq2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            case 18695: {
                this.aaa((exq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void aaa(SFVector3 sFVector3, nir nir2, int n, SFGUID sFGUID) {
        if (this.esh) {
            nhv.acy("SFCityAddOnPersistenceInfo", "initializeCityAddOnActivation() Already out collecting info");
            return;
        }
        this.esh = true;
        dql dql2 = (dql)SFGamelogicInfo.sel().get(n);
        this.esk = dql2.jkp();
        this.esi = n;
        this.esj = sFGUID;
        this.aad(sFVector3, nir2);
    }

    private void aad(SFVector3 sFVector3, nir nir2) {
        this.esl = sFVector3;
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector33 = nir.aaa(nir2, sFVector32);
        sFVector33.normalize();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector33);
        mhp2.setLength(10.0f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (this.esl == null || mrn2.ResourceTypes == null || mrn2.ResourceTypes.length == 0 || this.esk == null || this.esk.size() == 0) {
            this.esh = false;
            return;
        }
        float f = Float.MAX_VALUE;
        int n = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            float f2;
            if (!this.aih(mrn2.ResourceTypes[i]) || this.agh(mrn2.bncs[i]) || this.agi(mrn2.bncs[i]) || !((f2 = mrn2.bldl[i]) < f)) continue;
            f = f2;
            n = i;
        }
        if (n < 0) {
            this.esh = false;
            return;
        }
        if (mrn2.bncs != null && mrn2.bncs.length > n && mrn2.bncs[n] != null) {
            this.agj(mrn2.bncs[n]);
        } else {
            this.esh = false;
        }
    }

    private boolean aih(int n) {
        for (Integer n2 : this.esk) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    private boolean agh(SFGUID sFGUID) {
        return SFGUID.RESERVED_GUID.equals(sFGUID);
    }

    private boolean agi(SFGUID sFGUID) {
        if (!SFDarkfallConfig.sah()) {
            return false;
        }
        return !SFDarkfallConfig.dwp(sFGUID.getNodeID());
    }

    private void agj(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (!sFGUID.equals(this.GUID));
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, sFGUID);
        gdv2.avf(true);
        gdv2.cqr(1);
        this.MessageDelegator.abd(gdv2);
    }

    private void aaa(gdw gdw2) {
        if (gdw2.nla == null) {
            this.esh = false;
            return;
        }
        exr exr2 = (exr)this.MessageDelegator.aap(18750, this.getGUID(), gdw2.nla);
        exr2.acom = true;
        exr2.aai(this.esi);
        exr2.ajz(this.esj);
        exr2.avt(this.fxz.getGUID());
        this.MessageDelegator.abd(exr2);
        this.esh = false;
    }

    private void aaa(exq exq2) {
        if (exq2.kph() == 0) {
            return;
        }
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = chf.aad(exq2);
        if (sFChatConstants$ChatNotificationType != null) {
            this.aad(sFChatConstants$ChatNotificationType);
        }
    }

    private void aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.fxz.getGUID());
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = null;
        this.MessageDelegator.abd(euj2);
    }
}

