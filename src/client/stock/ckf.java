// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ckf
extends ckq {
    private boolean ppe = false;
    private boolean ppn = true;
    private boolean ppo = false;
    private float ppp = 10.0f;
    private float ppq = 4.0f;
    private float ppr;
    private float pps;
    private float ppt;
    private boolean ppu = false;
    private boolean ppv = false;
    private boolean ppw = false;
    private Map ppd = ner.rzk();

    public ckf(cjc cjc2) {
        super(cjc2);
    }

    public void amn(boolean bl) {
        this.ppe = bl;
    }

    public final boolean bse(SFGUID sFGUID) {
        if (this.pte == null || this.ptd == null || this.ptd.gau() == null) {
            return false;
        }
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(8192);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ptd.gau());
        mkj2.bmh(sFGUID != null ? sFGUID : SFGUID.RESERVED_GUID);
        this.MessageDelegator.aaa(mkj2);
        return true;
    }

    public void amp(boolean bl) {
        this.ppn = bl;
    }

    public void amq(boolean bl) {
        this.ppo = bl;
    }

    public void ahy(float f) {
        this.ppr = f;
        this.ppu = true;
    }

    public void ahz(float f) {
        this.pps = f;
        this.ppv = true;
    }

    public void aia(float f) {
        this.ppt = f;
        this.ppw = true;
    }

    public void aib(float f) {
        this.ppp = f;
    }

    public void aic(float f) {
        this.ppq = f;
    }

    @Override
    public final void gdr() {
        assert (this.ptd != null);
        assert (this.ptd.gau() != null);
        assert (this.pte != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(8);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ptd.gau());
        mkj2.bmh(this.pte);
        this.MessageDelegator.aaa(mkj2);
    }

    @Override
    public final void gds() {
        assert (this.ptd != null);
        assert (this.ptd.gau() != null);
        assert (this.pte == null);
        mkb mkb2 = (mkb)this.MessageDelegator.aae(3341);
        mkb2.ajnu = true;
        mkb2.afs = this.GUID;
        mkb2.eer = this.ptd.gau();
        mkb2.Type = 961;
        if (this.ppu) {
            mkb2.Type |= 0x400;
            mkb2.ppr = this.ppr;
        }
        if (this.ppv) {
            mkb2.Type |= 0x800;
            mkb2.pps = this.pps;
        }
        if (this.ppw) {
            mkb2.Type |= 0x1000;
            mkb2.ppt = this.ppt;
        }
        mkb2.njs = true;
        mkb2.bljh = this.ppe;
        mkb2.blkm = this.ppn;
        mkb2.blkn = this.ppo;
        mkb2.ppp = this.ppp;
        mkb2.ppq = this.ppq;
        this.MessageDelegator.aaa(mkb2);
        this.ppd.put(mkb2.getGUID(), mkb2);
    }

    @Override
    public final void gdt() {
        assert (this.ptd != null);
        assert (this.ptd.gau() != null);
        assert (this.pte != null);
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5376: {
                this.aaa((msm)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public final void gdu() {
        assert (this.ptd != null);
        assert (this.pte != null);
        mkb mkb2 = (mkb)this.MessageDelegator.aae(3341);
        mkb2.blu(this.GUID);
        mkb2.Type = 2;
        mkb2.ahm(this.pte);
        this.MessageDelegator.aaa(mkb2);
        this.pte = null;
    }

    @Override
    public final void aac(nip nip2) {
        assert (this.ptd != null);
        assert (nip2 != null);
        if (this.pte == null) {
            return;
        }
        mka mka2 = (mka)this.MessageDelegator.aae(3349);
        mka2.blu(this.GUID);
        mka2.ahm(this.pte);
        mka2.ipk = nip2.btmc;
        mka2.blji = nip2.shi();
        mka2.Rotation = nip2.shj();
        mka2.bljs = nip2.btmd;
        this.MessageDelegator.aaa(mka2);
    }

    @Override
    public final void aad(nip nip2) {
        Object object;
        assert (this.ptd != null);
        assert (nip2 != null);
        if (this.pte == null) {
            return;
        }
        if (SFDarkfallConfig.sah()) {
            object = nip2.shi();
            ((nmm)object).bann = (int)((float)((nmm)object).bann + 65536.0f);
            nip2 = new nip(nip2.btmc, (nmm)object, nip2.shj(), nip2.btmd);
        }
        object = (mkb)this.MessageDelegator.aae(3341);
        ((mfr)object).blu(this.GUID);
        ((mkb)object).Type = 8;
        ((mkn)object).ahm(this.pte);
        ((mkb)object).ipk = nip2.btmc;
        ((mkb)object).blji = nip2.shi();
        ((mkb)object).Rotation = nip2.shj();
        ((mkb)object).bljs = nip2.btmd;
        this.MessageDelegator.aaa((mfr)object);
    }

    private void aaa(msm msm2) {
        mfr mfr2 = (mfr)this.ppd.remove(msm2.qvs());
        if (mfr2 == null) {
            nhv.aav(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() Could not find request " + String.valueOf(msm2.qvs()));
            return;
        }
        if (msm2.kph() != 0) {
            if (this.pte == null) {
                nhv.aav(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() StreamController could not be created: " + msm2.kph());
            }
            nhv.aav(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() Something went wrong. ErrorCode=" + msm2.kph());
            return;
        }
        switch (mfr2.getRequestType()) {
            case 3341: {
                if (this.pte != null) {
                    nhv.aav(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() StreamControllerGUID is already set.");
                    return;
                }
                this.pte = msm2.gau();
                this.gdr();
                break;
            }
            default: {
                nhv.aav(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() Unhandled physicsresponse with RequestType=" + mfr2.getRequestType());
                nhv.aav(5, "SFAnimationStreamControllerManager", "handlePhysicsResponse() GUID=" + String.valueOf(this.GUID) + " MeshObject=" + String.valueOf(this.ptd.getGUID()));
                return;
            }
        }
    }
}

