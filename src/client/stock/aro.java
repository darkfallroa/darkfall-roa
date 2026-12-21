// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class aro
extends cgf {
    private static final Set ggh = new HashSet<Integer>(Arrays.asList(SFResourceConstants.uuo, SFResourceConstants.vaf));
    private SFVector3 esl = null;
    private boolean ggi = false;
    private static final float ggj = 10.0f;
    private final arp ggk;

    public aro(arp arp2) {
        this.ggk = arp2;
    }

    public void aaf(SFVector3 sFVector3, nir nir2) {
        if (this.ggi) {
            nhv.acy("SFObeliskAltarSeeker", "Unable to seek, request already in progress");
            return;
        }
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

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (this.esl == null || mrn2.ResourceTypes == null || mrn2.ResourceTypes.length == 0 || ggh == null || ggh.size() == 0) {
            this.ggi = false;
            this.ggk.bxn();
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
            this.ggi = false;
            this.ggk.bxn();
            return;
        }
        if (mrn2.bncs != null && mrn2.bncs.length > n && mrn2.bncs[n] != null) {
            this.agj(mrn2.bncs[n]);
        } else {
            this.ggk.bxn();
            this.ggi = false;
        }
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
            nhv.acy("SFObeliskAltarSeeker", "handleObjectInfoGUIDResponse() PhysicalObjectGUID == null");
            this.ggi = false;
            this.ggk.bxn();
            return;
        }
        this.ggi = false;
        this.ggk.ahx(gdw2.nla);
    }

    private boolean aih(int n) {
        for (Integer n2 : ggh) {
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
        if (SFDarkfallConfig.dwp(sFGUID.getNodeID())) {
            return false;
        }
        nhv.acv("SFObeliskAltarSeeker", "skipObject() Skipping client object ");
        return true;
    }
}

