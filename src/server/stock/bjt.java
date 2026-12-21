// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class bjt
extends fgx {
    private int EffectType = 0;
    private int cwL = 0;
    private float eS = 0.0f;
    private float Magnitude = 0.0f;
    private float Radius = 0.0f;

    public int es() {
        return this.EffectType;
    }

    public void ab(int n2) {
        this.EffectType = n2;
    }

    public int OP() {
        return this.cwL;
    }

    public void if(int n2) {
        this.cwL = n2;
    }

    public float bH() {
        return this.eS;
    }

    public void q(float f2) {
        this.eS = f2;
    }

    public float OQ() {
        return this.Magnitude;
    }

    public void cJ(float f2) {
        this.Magnitude = f2;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        bjt bjt2 = (bjt)kor2;
        bjt2.ab(this.EffectType);
        bjt2.if(this.cwL);
        bjt2.q(this.eS);
        bjt2.cJ(this.Magnitude);
        bjt2.setRadius(this.Radius);
    }

    @Override
    protected void Ne() {
        assert (this.loO != null);
        this.c(this.loO);
    }

    private void c(oe oe2) {
        bib bib2 = (bib)this.HM.jm(oe2.IY);
        if (bib2 == null) {
            dkh.c(5, "SFFlameThrowerSkill", "sendFunctionFlameThrowerEffectMessage() Could not find parentskill '" + Xl.getName(oe2.IY) + "' of skill '" + this.getName() + "'");
            return;
        }
        assert (bib2.cnW().brV != null);
        assert (bib2.cnW().brW != null);
        SFVector3 sFVector3 = bib2.cnW().brV;
        jei jei2 = bib2.cnW().brW;
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector33 = jei2.cx(sFVector32);
        sFVector33.normalize();
        kgq kgq2 = (kgq)this.MessageDelegator.a(9230, this.GUID, this.MessageDelegator.getGUID());
        kgq2.bt = this.getFunctionType();
        kgq2.SourceObjectGUID = this.HM.bWI().getGUID();
        kgq2.TargetObjectGUID = oe2.TargetObjectGUID;
        kgq2.IW = kgq2.SourceObjectGUID;
        kgq2.NG = this.HM.bWI().br();
        kgq2.IY = oe2.IY;
        kgq2.IZ = oe2.IZ;
        kgq2.Magnitude = this.Magnitude;
        kgq2.Duration = 6.0;
        kgq2.hFe = 1.0f;
        kgq2.a(oe2.IV);
        kgq2.hQ = oe2.hQ;
        kgq2.EffectType = this.EffectType;
        kgq2.dva = 0;
        kgq2.dvb = 1;
        kgq2.EffectDuration = -3.0;
        kgq2.hFg = this.HM.Gw(oe2.hQ);
        kgq2.Ja = oe2.Ja;
        kgq2.SourcePosition = oe2.SourcePosition;
        kgq2.eS = this.eS;
        kgq2.Radius = this.Radius;
        kgq2.dYj = this.HM.bWI().bu().getGUID();
        kgq2.Position = sFVector3;
        kgq2.Direction = sFVector33;
        kgq2.SourceRotation = jei2;
        kgq2.cOv = new int[]{lft.kYb, lft.lde};
        kgq2.krc = lmr.lnF;
        kgq2.cwL = this.cwL;
        this.MessageDelegator.x(kgq2);
    }
}

