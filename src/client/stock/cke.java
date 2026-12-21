// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;

public class cke
extends ckq {
    private Map ppd = ner.rzk();

    public cke(cjc cjc2) {
        super(cjc2);
    }

    @Override
    public void gdr() {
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
    public void gds() {
        mjz mjz2 = (mjz)this.MessageDelegator.aae(3348);
        mjz2.blu(this.GUID);
        mjz2.ayg(true);
        mjz2.bmr(true);
        mjz2.bjk(true);
        mjz2.ahm(this.ptd.gau());
        mjz2.bmq(false);
        mjz2.setType(33);
        this.MessageDelegator.aaa(mjz2);
        this.ppd.put(mjz2.GUID, mjz2);
    }

    @Override
    public void gdt() {
        assert (this.ptd != null);
        assert (this.ptd.gau() != null);
        assert (this.pte != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(16);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ptd.gau());
        mkj2.bmh(this.pte);
        this.MessageDelegator.aaa(mkj2);
    }

    @Override
    public void gdu() {
        assert (this.ptd != null);
        assert (this.pte != null);
        mjz mjz2 = (mjz)this.MessageDelegator.aae(3348);
        mjz2.blu(this.GUID);
        mjz2.setType(2);
        mjz2.ahm(this.pte);
        this.MessageDelegator.aaa(mjz2);
        this.pte = null;
    }

    @Override
    public void aac(nip nip2) {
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
    public void aad(nip nip2) {
        assert (this.ptd != null);
        assert (nip2 != null);
        if (this.pte == null) {
            return;
        }
        mjz mjz2 = (mjz)this.MessageDelegator.aae(3348);
        mjz2.blu(this.GUID);
        mjz2.setType(8);
        mjz2.ahm(this.pte);
        mjz2.drb(nip2.btmc);
        mjz2.aaa(nip2.shi());
        mjz2.setRotation(nip2.shj());
        this.MessageDelegator.aaa(mjz2);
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

    private void aaa(msm msm2) {
        mfr mfr2 = (mfr)this.ppd.remove(msm2.qvs());
        if (mfr2 == null) {
            return;
        }
        if (msm2.kph() != 0) {
            if (this.pte == null) {
                // empty if block
            }
            return;
        }
        switch (mfr2.getRequestType()) {
            case 3348: {
                if (this.pte != null) {
                    return;
                }
                this.pte = msm2.gau();
                this.gdr();
                break;
            }
            default: {
                return;
            }
        }
    }
}

