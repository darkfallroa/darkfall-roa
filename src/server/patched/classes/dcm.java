// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcm
extends bib {
    private int eor = 0;
    private float aaD = 0.0f;
    private float eos = 0.0f;
    private float eot = 0.0f;
    private float aaH = 0.0f;
    private float eou = 0.0f;
    private float eov = 0.0f;
    private float fJ = 0.0f;
    private float eaB = 0.0f;
    private float eaC = 0.0f;
    private float eow = 0.0f;

    public int aoz() {
        return this.eor;
    }

    public void nA(int n) {
        this.eor = n;
    }

    public float Zs() {
        return this.aaD;
    }

    public void au(float f) {
        this.aaD = f;
    }

    public float aoA() {
        return this.eos;
    }

    public void eI(float f) {
        this.eos = f;
    }

    public float aoB() {
        return this.eot;
    }

    public void eJ(float f) {
        this.eot = f;
    }

    public float aoC() {
        return this.aaH;
    }

    public void ay(float f) {
        this.aaH = f;
    }

    public float aoD() {
        return this.eou;
    }

    public void eK(float f) {
        this.eou = f;
    }

    public float aoE() {
        return this.eov;
    }

    public void eL(float f) {
        this.eov = f;
    }

    public float cc() {
        return this.fJ;
    }

    public void v(float f) {
        this.fJ = f;
    }

    public float ajO() {
        return this.eaB;
    }

    public void dS(float f) {
        this.eaB = f;
    }

    public float ajP() {
        return this.eaC;
    }

    public void dT(float f) {
        this.eaC = f;
    }

    public float aoF() {
        return this.eow;
    }

    public void eM(float f) {
        this.eow = f;
    }

    public float D(int n) {
        switch (n) {
            case 1: {
                return this.HM.bWI().aup().q(this.eor);
            }
            case 2: {
                return this.aaD;
            }
            case 14: {
                return this.eos;
            }
            case 22: {
                return this.eot;
            }
            case 9: {
                return this.aaH;
            }
            case 15: {
                return this.eou;
            }
            case 16: {
                return this.eov;
            }
            case 19: {
                return this.fJ;
            }
            case 23: {
                return this.eaB;
            }
            case 13: {
                return this.eaC;
            }
            case 17: {
                return this.eow;
            }
        }
        return super.D(n);
    }

    @Override
    protected void a(oe oe2) {
        float f;
        oe2.SourcePosition = this.HM.bWI().bu() != null ? this.HM.bWI().bu().getPosition() : oe2.TargetPosition;
        oe2.IW = this.HM.bWI().getGUID();
        oe2.IX = this.HM.bWI().getObjectType();
        oe2.IY = this.SkillType;
        oe2.IZ = djw.c((kor)this, 515);
        if (Xl.isDescendant(this.SkillType, arc.aRQ)) {
            oe2.Magnitude = djw.c((kor)this, 514);
            int n = this.HM.bWI().aup().jv(10400);
            if (n == 4 && lft.Kk(oe2.TargetResourceType)) {
                oe2.Magnitude = this.HM.bWI().iH().LI().bXY() ? (oe2.Magnitude *= 1.2f) : (oe2.Magnitude *= 1.3f);
            }
            if (this.HM.bWI().iH().LI().bXY()) {
                oe2.Magnitude = Xl.isDescendant(this.SkillType, arc.aRN) ? (oe2.Magnitude *= 2.0f) : (oe2.Magnitude *= 1.5f);
                if (oe2.Magnitude > 70.0f) {
                    oe2.Magnitude = 70.0f;
                }
            }
        } else if (Xl.isDescendant(this.SkillType, arc.aRS)) {
            oe2.Magnitude = djw.c((kor)this, 524);
        } else {
            dkh.c((int)5, (String)"SFContainerMeleeSkill", (String)("configureSubSkillParams() Unhandled melee skill '" + this.getName() + "'"));
            oe2.Magnitude = 0.0f;
        }
        oe2.Duration = 0.0f;
        if (DfMeleeCritical.ready(this.aoG(), this, oe2)) {
            float f2 = djw.c((kor)this, 513);
            oe2.Magnitude += f2;
        }
        if ((f = this.Nf()) > 0.0f) {
            oe2.Magnitude *= f;
        }
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        dcm dcm2 = (dcm)kor2;
        dcm2.nA(this.eor);
        dcm2.au(this.aaD);
        dcm2.eI(this.eos);
        dcm2.eJ(this.eot);
        dcm2.ay(this.aaH);
        dcm2.eK(this.eou);
        dcm2.eL(this.eov);
        dcm2.v(this.fJ);
        dcm2.dS(this.eaB);
        dcm2.dT(this.eaC);
        dcm2.eM(this.eow);
    }

    protected final boolean aoG() {
        if (!djw.am(0, 519)) {
            dkh.c((int)5, (String)"SFContainerMeleeSkill", (String)("performThreatCheck() SkillFunction '" + dzg.nv((int)519) + "' was not defined."));
            return false;
        }
        float f = djw.c((kor)this, 519);
        return this.bw(f);
    }
}

