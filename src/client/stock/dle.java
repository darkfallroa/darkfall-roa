// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dle
extends djq {
    protected int hfj = 0;
    protected int EffectType = 0;
    protected int hji = 0;
    protected int xku = 0;
    protected int xkr = 0;
    private int xhg = 0;
    private int xkv = 0;
    private int xks = 0;
    private float xkq = 0.0f;
    protected boolean xkw = false;
    protected boolean xkx = false;
    protected SFGUID xky = null;

    @Override
    public int cha() {
        return this.hfj;
    }

    public void aoe(int n) {
        this.hfj = n;
    }

    public int cff() {
        return this.EffectType;
    }

    public void ans(int n) {
        this.EffectType = n;
    }

    public int cin() {
        return this.hji;
    }

    public void aov(int n) {
        this.hji = n;
    }

    public int ixm() {
        return this.xku;
    }

    public void cbb(int n) {
        this.xku = n;
    }

    public int ixj() {
        return this.xkr;
    }

    public void caz(int n) {
        this.xkr = n;
    }

    public int ivx() {
        return this.xhg;
    }

    public void caq(int n) {
        this.xhg = n;
    }

    public int ixn() {
        return this.xkv;
    }

    public void cbc(int n) {
        this.xkv = n;
    }

    public int ixk() {
        return this.xks;
    }

    public void cba(int n) {
        this.xks = n;
    }

    public float ixi() {
        return this.xkq;
    }

    public void amv(float f) {
        this.xkq = f;
    }

    public boolean ixo() {
        return this.xkw;
    }

    public void ark(boolean bl) {
        this.xkw = bl;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9221: {
                this.aaa((fob)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void wjr() {
        if (this.vum == null || this.vum.TargetObjectGUID == null || this.rcs == null || this.rcs.isy() == null || this.rcs.isy().getMessageDelegator() == null || this.rcs.isy().getMessageDelegator().kbw() == null) {
            return;
        }
        SFObject sFObject = this.rcs.isy().getMessageDelegator().kbw().kbs().aad(this.vum.TargetObjectGUID);
        if (!(sFObject instanceof SFPhysicalObject)) {
            return;
        }
        int n = ((SFPhysicalObject)sFObject).getResourceType();
        if (n > 0 && n != this.vum.TargetResourceType && qsz.etr(n)) {
            this.vum.TargetResourceType = n;
        }
    }

    @Override
    public void imn() {
        assert (!this.xkx);
        assert (this.xky == null);
        assert (this.vum != null);
        dnw dnw2 = this.ixp();
        this.wjr();
        if (dnw2 == null) {
            nhv.aav(5, "SFModificationSkill", "beginPerforming() TargetGroup is null.");
            return;
        }
        if (!dnw2.cbr(this.vum.TargetResourceType)) {
            return;
        }
        this.xkx = true;
        this.aag(this.vum);
    }

    public final float arl(boolean bl) {
        assert (this.xkv > 0);
        assert (this.vum != null);
        assert (this.vum.hjm > 0);
        return this.aae(this.vum.hjm, this.xkv, bl);
    }

    protected final float amx(float f) {
        return f * this.xkq;
    }

    protected final float arm(boolean bl) {
        SFActiveSkill sFActiveSkill;
        assert (this.xkr > 0);
        assert (this.vum != null);
        if (this.xkr == 1) {
            return 0.0f;
        }
        dhf dhf2 = sFActiveSkill = bl ? this.rcs.xdi : this.rcs.bzj(this.vum.hjm);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFModificationSkill", "computeForce() ContainerSkill '" + kps.dww(this.vum.hjm) + "' was not found.");
            assert (false);
            return 0.0f;
        }
        return dhk.aad((dhf)sFActiveSkill, this.xks);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dle dle2 = (dle)dhf2;
        dle2.aoe(this.hfj);
        dle2.ans(this.EffectType);
        dle2.aov(this.hji);
        dle2.cbb(this.xku);
        dle2.caz(this.xkr);
        dle2.caq(this.xhg);
        dle2.cbc(this.xkv);
        dle2.cba(this.xks);
        dle2.amv(this.xkq);
        dle2.ark(this.xkw);
    }

    @Override
    public void imp() {
        assert (this.vum != null);
        assert (!this.xkw);
        dnw dnw2 = this.ixp();
        this.wjr();
        if (dnw2 == null) {
            nhv.aav(5, "SFModificationSkill", "doAction() TargetGroup is null.");
            return;
        }
        if (!dnw2.cbr(this.vum.TargetResourceType) && !dlq.afc(this.rcs.isy().getResourceType(), this.vum.TargetResourceType)) {
            return;
        }
        this.aag(this.vum);
    }

    @Override
    public final void imr() {
        this.xkx = false;
        if (this.xky != null) {
            this.bbl(this.xky);
            this.xky = null;
        }
    }

    @Override
    public final void ims() {
        this.xkx = false;
        if (this.xky != null) {
            this.bbl(this.xky);
            this.xky = null;
        }
    }

    protected final dnw ixp() {
        assert (this.hfj > 0);
        dnw dnw2 = dho.byu(this.hfj);
        if (dnw2 == null) {
            nhv.aav(5, "SFModificationSkill", "getTargetGroup() Could not find targetgroup " + this.hfj);
            return null;
        }
        return dnw2;
    }

    private void aaa(fob fob2) {
        if (fob2.xky == null) {
            nhv.aav(5, "SFModificationSkill", "handleFunctionObjectGUIDMessage() FunctionObjectGUID is null.");
            return;
        }
        if (this.xkx) {
            this.xky = fob2.xky;
        } else {
            assert (this.xky == null);
            this.bbl(fob2.xky);
        }
    }

    private void aag(dnq dnq2) {
        Object object;
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        if (this.xkw) {
            fnp2.ahvp = 4;
        }
        if (this.rcs.isy() instanceof cux) {
            object = (cux)this.rcs.isy();
            nhz nhz2 = ((cux)object).hgn().bjj(dnq2.hjm);
            fnp2.ahul = (int[])nhz2.bszv;
            fnp2.ahum = (float[])nhz2.bszw;
        }
        fnp2.hig = this.ilv();
        fnp2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnp2.TargetObjectGUID = dnq2.TargetObjectGUID;
        fnp2.hjk = fnp2.SourceObjectGUID;
        fnp2.hjl = this.rcs.isy().getResourceType();
        fnp2.hjm = dnq2.hjm;
        fnp2.drr = aiq.aaa(this.rcs.isy());
        fnp2.xsw = dnq2.xsw;
        fnp2.Magnitude = this.amx(dnq2.Magnitude);
        if (SFResourceConstants.emt(dnq2.TargetResourceType) && this.rcs.isy() instanceof cux && kps.adz(dnq2.hjm, SFSkillConstants.wap) && (object = ((cux)this.rcs.isy()).bes()) != null && ((aiq)object).vin() != null) {
            fnp2.Magnitude *= ((aiq)object).vin().vkh();
            fnp2.Magnitude *= ((aiq)object).vin().fcj(dnq2.hjm);
            fnp2.ahvp |= ((aiq)object).vin().xeh();
            ((aiq)object).vin().aaa(fnp2.Magnitude, dnq2.hjm, dnq2.TargetPosition);
        }
        if (this.rcs.isy() instanceof cux && (object = ((cux)this.rcs.isy()).bes()) != null && ((aiq)object).uvx() != null) {
            if (SFResourceConstants.emt(dnq2.TargetResourceType) && bsb.aya(this.EffectType)) {
                fnp2.Magnitude += ((aiq)object).uvx().fgm(this.EffectType);
            } else if (bsb.mqa > 0 && this.EffectType == bsb.mqa) {
                fnp2.Magnitude *= 1.0f + ((aiq)object).uvx().xij();
            }
        }
        fnp2.Duration = dnq2.Duration;
        fnp2.ahui = this.arm(dnq2.xta);
        fnp2.aaa(dnq2.njz);
        fnp2.hjo = dnq2.hjo;
        fnp2.EffectType = this.EffectType;
        fnp2.hji = this.hji;
        fnp2.xku = this.xku;
        fnp2.EffectDuration = this.arl(dnq2.xta);
        fnp2.ahun = this.rcs.bzu(dnq2.hjo);
        fnp2.ahuo = this.rcs.isy().haw();
        fnp2.xsx = dnq2.xsx;
        fnp2.xsy = dnq2.xsy;
        fnp2.lgd = dnq2.lgd;
        fnp2.CauseObjectAlignmentSuspicious = dnq2.CauseObjectAlignmentSuspicious;
        fnp2.CauseObjectRaceAlliance = dnq2.CauseObjectRaceAlliance;
        fnp2.CauseObjectLawful = dnq2.CauseObjectLawful;
        fnp2.CauseObjectDuelData = dnq2.CauseObjectDuelData;
        fnp2.egp = dnq2.egp;
        fnp2.hjn = dnq2.hjn;
        fnp2.SourcePosition = dnq2.SourcePosition;
        fnp2.njt = dnq2.njt;
        fnp2.TargetPosition = dnq2.TargetPosition;
        fnp2.TargetResourceType = dnq2.TargetResourceType;
        fnp2.pey = dnq2.pey;
        fnp2.xsz = dnq2.xsz;
        if (fnp2.ahuk == 0 && this.rcs.isy() instanceof cux && ((cux)this.rcs.isy()).bes() != null && ((cux)this.rcs.isy()).bes().vin() != null) {
            object = ((cux)this.rcs.isy()).bes().vin();
            fnp2.ahuk = ((qta)object).euh(dnq2.hjm);
            fnp2.cmaf = ((qta)object).ett(dnq2.hjm);
        }
        this.MessageDelegator.abf(fnp2);
    }
}

