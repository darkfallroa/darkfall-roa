// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;

public class cza
extends caj {
    private SFSkillPowerConstants$RadiusTypes ehY = null;
    private boolean rS = false;
    private boolean dzf = false;
    private int cOw = 0;

    public SFSkillPowerConstants$RadiusTypes aml() {
        return this.ehY;
    }

    public void a(SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes) {
        this.ehY = sFSkillPowerConstants$RadiusTypes;
    }

    public boolean amm() {
        return this.rS;
    }

    public void eZ(boolean bl2) {
        this.rS = bl2;
    }

    public boolean amn() {
        return this.dzf;
    }

    public void ek(boolean bl2) {
        this.dzf = bl2;
    }

    public int amo() {
        return this.cOw;
    }

    public void mX(int n2) {
        this.cOw = n2;
    }

    @Override
    public final float er(float f2) {
        assert (this.ehY != null);
        assert (f2 > 0.0f);
        return hhi.a(this.ehY, f2);
    }

    @Override
    protected void ZO() {
        assert (!this.dqO);
        assert (this.dqP == null);
        assert (this.loO != null);
        this.dqO = true;
        this.f(this.loO);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        cza cza2 = (cza)kor2;
        cza2.a(this.ehY);
        cza2.eZ(this.rS);
        cza2.ek(this.dzf);
        cza2.mX(this.cOw);
    }

    @Override
    protected void Ne() {
        assert (this.loO != null);
        assert (!this.dvh);
        this.f(this.loO);
    }

    private void f(oe oe2) {
        assert (oe2.TargetObjectGUID != null);
        jic jic2 = (jic)this.MessageDelegator.a(9224, this.GUID, this.MessageDelegator.getGUID());
        if (this.dvh) {
            jic2.aYS = 4;
        }
        jic2.bt = this.getFunctionType();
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
        jic2.EffectType = this.EffectType;
        jic2.dva = this.dva;
        jic2.dvb = this.dvb;
        jic2.EffectDuration = this.aaJ();
        jic2.hFg = this.HM.Gw(oe2.hQ);
        jic2.Ja = oe2.Ja;
        jic2.SourcePosition = oe2.SourcePosition;
        jic2.Radius = this.er(oe2.Power);
        jic2.Position = oe2.TargetPosition;
        jic2.jAP = kiv.Hn(oe2.IX);
        bks bks2 = this.aaL();
        if (bks2 == null) {
            dkh.c(5, "SFAreaModificationSkill", "sendFunctionAreaEffectMessage() TargetGroup is null.");
            return;
        }
        jic2.cOv = bks2.ResourceTypes;
        if (this.rS) {
            jic2.dzd = null;
        }
        jic2.cOw = this.cOw;
        jic2.dzf = this.dzf;
        if (!jic2.TargetObjectGUID.equals(bvd.cZl)) {
            jic2.IU = oe2.IU;
            jic2.TargetResourceType = oe2.TargetResourceType;
        }
        if (jic2.dzf && oe2.IT != null) {
            assert (jic2.IU != null);
            jic2.IT = oe2.IT;
        }
        this.MessageDelegator.x(jic2);
    }
}

