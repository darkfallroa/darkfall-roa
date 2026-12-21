// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;
import spenefett.util.SFVector3;

public class jjr
extends fgx {
    private float dvg = 0.0f;
    private int duZ = 0;
    private int dvc = 0;
    private int dvf = 0;
    private SFSkillPowerConstants$RadiusTypes ehY = null;
    private boolean dzf = false;

    public float aaH() {
        return this.dvg;
    }

    public void ds(float f2) {
        this.dvg = f2;
    }

    @Override
    public int aaA() {
        return this.duZ;
    }

    public void kE(int n2) {
        this.duZ = n2;
    }

    public int aaD() {
        return this.dvc;
    }

    public void kH(int n2) {
        this.dvc = n2;
    }

    public int aaG() {
        return this.dvf;
    }

    public void kK(int n2) {
        this.dvf = n2;
    }

    public SFSkillPowerConstants$RadiusTypes aml() {
        return this.ehY;
    }

    public void a(SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes) {
        this.ehY = sFSkillPowerConstants$RadiusTypes;
    }

    public boolean amn() {
        return this.dzf;
    }

    public void ek(boolean bl2) {
        this.dzf = bl2;
    }

    @Override
    public final float er(float f2) {
        assert (this.ehY != null);
        assert (f2 > 0.0f);
        return hhi.a(this.ehY, f2);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        jjr jjr2 = (jjr)kor2;
        jjr2.ds(this.dvg);
        jjr2.kE(this.duZ);
        jjr2.kH(this.dvc);
        jjr2.kK(this.dvf);
        jjr2.a(this.ehY);
        jjr2.ek(this.dzf);
    }

    @Override
    protected void Ne() {
        assert (this.loO != null);
        assert (this.loO.Jb > 0);
        aod aod2 = (aod)hsj.bvU().get(this.loO.Jb);
        if (aod2 == null) {
            dkh.c(5, "SFMissileModificationSkill", "doAction() No missileinfo mapped to missileinfotype " + this.loO.Jb);
            return;
        }
        if (aod2.Aw() == null) {
            dkh.c(5, "SFMissileModificationSkill", "doAction() NaturalMissileInfo is null in missile: " + aod2);
            return;
        }
        boolean bl2 = lft.JM(aod2.br());
        bks bks2 = null;
        bks2 = bl2 ? this.Fr(lji.llJ) : this.Fr(this.duZ);
        if (bks2 == null) {
            dkh.c(5, "SFMissileModificationSkill", "doAction() TargetGroup is null.");
            return;
        }
        if (!bks2.im(this.loO.TargetResourceType)) {
            return;
        }
        if (aod2.Aw().bBD()) {
            this.a(this.loO, aod2.Aw(), bks2);
        } else {
            this.a(this.loO, aod2.Aw());
        }
    }

    private float bL(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 > 0);
        return this.bW(n2, n3);
    }

    private float dt(float f2) {
        return f2 * this.dvg;
    }

    private float aaK() {
        assert (this.dvc > 0);
        assert (this.loO != null);
        if (this.dvc == 1) {
            return 0.0f;
        }
        kor kor2 = this.HM.jm(this.loO.IY);
        if (kor2 == null) {
            dkh.c(5, "SFMissileModificationSkill", "computeForce() ContainerSkill '" + Xl.getName(this.loO.IY) + "' was not found.");
            assert (false);
            return 0.0f;
        }
        return djw.c(kor2, this.dvf);
    }

    private bks Fr(int n2) {
        assert (n2 > 0);
        bks bks2 = lji.Fr(n2);
        if (bks2 == null) {
            dkh.c(5, "SFMissileModificationSkill", "getTargetGroup() Could not find targetgroup " + n2);
            return null;
        }
        return bks2;
    }

    private void a(oe oe2, idn idn2, bks bks2) {
        assert (oe2 != null);
        assert (oe2.TargetObjectGUID != null);
        assert (idn2 != null);
        assert (bks2 != null);
        jic jic2 = (jic)this.MessageDelegator.a(9224, this.GUID, this.MessageDelegator.getGUID());
        jic2.bt = lmr.lnI;
        jic2.SourceObjectGUID = this.HM.bWI().getGUID();
        jic2.TargetObjectGUID = oe2.TargetObjectGUID;
        jic2.IW = jic2.SourceObjectGUID;
        jic2.NG = this.HM.bWI().br();
        jic2.IY = oe2.IY;
        jic2.IZ = oe2.IZ;
        jic2.Magnitude = this.dt(oe2.Magnitude);
        jic2.Duration = oe2.Duration;
        jic2.hFe = this.aaK();
        jic2.a(oe2.IV);
        jic2.hQ = oe2.hQ;
        jic2.EffectType = idn2.EffectType;
        jic2.dvb = 1;
        jic2.SourcePosition = oe2.SourcePosition;
        jic2.Radius = this.er(oe2.Power);
        jic2.Position = oe2.TargetPosition;
        jic2.cOv = bks2.ResourceTypes;
        jic2.cOw = lmr.lnF;
        jic2.dzf = this.dzf;
        jic2.hFg = this.HM.Gw(oe2.hQ);
        jic2.Ja = oe2.Ja;
        jic2.jAP = kiv.Hn(oe2.IX);
        if (!jic2.TargetObjectGUID.equals(bvd.cZl)) {
            jic2.IU = oe2.IU;
            jic2.TargetResourceType = oe2.TargetResourceType;
        }
        if (idn2.bBE()) {
            jic2.dva = 1;
            jic2.EffectDuration = this.bL(this.loO.IY, 258);
        } else {
            jic2.dva = 5;
            jic2.EffectDuration = this.bL(this.loO.IY, 260);
        }
        this.MessageDelegator.x(jic2);
        float f2 = jic2.hFe;
        if (izc.B(f2, 1.0E-6f)) {
            return;
        }
        if (!lft.Jb(oe2.TargetResourceType)) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(oe2.TargetPosition);
        sFVector3.subtract(oe2.SourcePosition);
        sFVector3.normalize();
        if (sFVector3.isZero()) {
            sFVector3 = new SFVector3(Math.random(), Math.random(), Math.random());
            sFVector3.normalize();
        }
        if (f2 < 0.0f) {
            sFVector3.negate();
            f2 = -f2;
        }
        bla bla2 = (bla)this.MessageDelegator.a(4622, this.GUID, bvd.cXy);
        bla2.bp = oe2.IU;
        bla2.Direction = sFVector3;
        bla2.cCz = f2;
        this.MessageDelegator.w(bla2);
    }

    private void a(oe oe2, idn idn2) {
        assert (oe2 != null);
        assert (oe2.TargetObjectGUID != null);
        assert (idn2 != null);
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.getFunctionType();
        gsx2.SourceObjectGUID = this.HM.bWI().getGUID();
        gsx2.TargetObjectGUID = oe2.TargetObjectGUID;
        gsx2.IW = gsx2.SourceObjectGUID;
        gsx2.NG = this.HM.bWI().br();
        gsx2.IY = oe2.IY;
        gsx2.IZ = oe2.IZ;
        gsx2.Magnitude = this.dt(oe2.Magnitude);
        gsx2.Duration = oe2.Duration;
        gsx2.hFe = this.aaK();
        gsx2.a(oe2.IV);
        gsx2.hQ = oe2.hQ;
        gsx2.EffectType = idn2.EffectType;
        gsx2.dvb = 1;
        gsx2.hFg = this.HM.Gw(oe2.hQ);
        gsx2.Ja = oe2.Ja;
        gsx2.SourcePosition = oe2.SourcePosition;
        if (idn2.bBE()) {
            gsx2.dva = 1;
            gsx2.EffectDuration = this.bL(this.loO.IY, 258);
        } else {
            gsx2.dva = 5;
            gsx2.EffectDuration = this.bL(this.loO.IY, 260);
        }
        this.MessageDelegator.x(gsx2);
        float f2 = gsx2.hFe;
        if (izc.B(f2, 1.0E-6f)) {
            return;
        }
        if (!lft.Jb(oe2.TargetResourceType)) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(oe2.TargetPosition);
        sFVector3.subtract(oe2.SourcePosition);
        sFVector3.normalize();
        if (sFVector3.isZero()) {
            sFVector3 = new SFVector3(Math.random(), Math.random(), Math.random());
            sFVector3.normalize();
        }
        if (f2 < 0.0f) {
            sFVector3.negate();
            f2 = -f2;
        }
        bla bla2 = (bla)this.MessageDelegator.a(4622, this.GUID, bvd.cXy);
        bla2.bp = oe2.IU;
        bla2.Direction = sFVector3;
        bla2.cCz = f2;
        this.MessageDelegator.w(bla2);
    }
}

