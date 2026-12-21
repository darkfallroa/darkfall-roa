// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bvi {
    private static final boolean cZB = true;
    private SFVector3 cZC = null;
    private jei cZD = null;
    private SFVector3 cZE = null;
    private jei cZF = null;
    private double StartTime = 0.0;
    private double cZG = 0.0;
    private bdf nH = null;
    private boolean cZH = false;
    private SFVector3 cZI = new SFVector3();
    private jei cZJ = new jei();
    private int acs = -1;
    private exv MessageDelegator = null;
    private boolean ServerObject = true;
    private boolean cZK = false;
    private ajq cZL = null;
    private mq aQa = null;
    private boolean vJ = true;
    private ik cZM = null;

    public void cleanUp() {
        if (this.cZM != null) {
            this.cZM.cleanUp();
            this.cZM = null;
        }
        if (this.cZL != null) {
            this.MessageDelegator.bv(this.cZL.getGUID());
            this.cZL = null;
        }
    }

    public void a(String string, int n2, String string2, int n3) {
        assert (this.cZM != null);
        this.cZM.c(string, n2);
        this.cZM.b(string2, n3);
    }

    public void c(int n2, int n3, int n4, int n5) {
        assert (this.nH != null);
        assert (this.MessageDelegator != null);
        if (this.cZM == null) {
            this.cZM = new ik();
        }
        this.cZM.ak(n2);
        this.cZM.an(n3);
        this.cZM.al(n4);
        this.cZM.am(n5);
        this.cZM.b(this.nH);
        this.cZM.setMessageDelegator(this.MessageDelegator);
    }

    public void initialize() {
        this.cZH = false;
        this.acs = 0;
        if (this.ServerObject) {
            return;
        }
        assert (this.nH != null);
        if (this.cZL != null) {
            this.MessageDelegator.bv(this.cZL.getGUID());
            this.cZL = null;
        }
        this.cZL = new ajq(this.nH);
        this.cZL.setGUID(this.MessageDelegator.DT());
        this.cZL.bh(true);
        this.cZL.B(this.cZC);
        this.cZL.f(this.cZD);
        this.cZL.setStartTime(this.StartTime);
        this.cZL.C(this.cZE);
        this.cZL.g(this.cZF);
        this.cZL.B(this.StartTime + this.cZG);
        this.cZL.setInterpolationType(0);
        this.MessageDelegator.a(this.cZL);
        this.cZL.xR();
        this.aQa = new mq();
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.nH != null);
        assert (this.cZC != null);
        assert (this.cZD != null);
        assert (this.cZE != null);
        assert (this.cZF != null);
        assert (this.MessageDelegator != null);
        if (this.cZH) {
            return;
        }
        if (!this.nH.isReadyToRun()) {
            return;
        }
        if (sFGameTime.TotalTime < this.StartTime) {
            return;
        }
        if (this.ServerObject) {
            this.u(sFGameTime);
        } else {
            this.v(sFGameTime);
        }
    }

    public void Xu() {
        if (this.cZH) {
            return;
        }
        if (this.acs < 0) {
            return;
        }
        assert (this.nH != null);
        assert (this.cZC != null);
        assert (this.cZD != null);
        assert (this.cZE != null);
        assert (this.cZF != null);
        assert (this.MessageDelegator != null);
        mq mq2 = new mq(this.acs + 2, this.cZI, this.cZJ, true);
        aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.nH.getGUID(), bvd.cVY);
        aqz2.RV = 4;
        aqz2.aQa = mq2;
        this.MessageDelegator.w(aqz2);
        if (this.cZL != null) {
            this.MessageDelegator.bv(this.cZL.getGUID());
            this.cZL = null;
        }
    }

    private void u(SFGameTime sFGameTime) {
        int n2 = dgt.ab(sFGameTime.TotalTime);
        if (n2 == this.acs) {
            return;
        }
        this.acs = n2;
        float f2 = (float)((sFGameTime.TotalTime - this.StartTime) / this.cZG);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            this.cZH = true;
            f2 = 1.0f;
        }
        SFVector3.lerpOut(this.cZC, this.cZE, f2, this.cZI);
        this.cZJ.c(this.cZD, this.cZF, f2);
        this.nH.k(this.cZI, this.cZJ);
        if (this.cZK || this.cZH) {
            aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.nH.getGUID(), bvd.cVY);
            aqz2.RV = 1;
            aqz2.Position = this.cZI;
            aqz2.Rotation = this.cZJ;
            this.MessageDelegator.w(aqz2);
        }
    }

    private void v(SFGameTime sFGameTime) {
        if (this.vJ && this.cZM != null) {
            this.cZM.b(new SFVector3(this.cZE), new jei(this.cZF));
        }
        this.vJ = false;
        float f2 = (float)((sFGameTime.TotalTime - this.StartTime) / this.cZG);
        f2 = izc.r(f2, 0.0f, 1.0f);
        SFVector3.lerpOut(this.cZC, this.cZE, f2, this.cZI);
        this.cZJ.c(this.cZD, this.cZF, f2);
        if (this.nH != null) {
            this.nH.Q(this.cZI);
            this.nH.m(this.cZJ);
        }
        if (sFGameTime.TotalTime > this.cZG + this.StartTime) {
            dkh.c(0, "SFMeshObjectAnimator", "doClientAnimation() Done Animating");
            this.cZH = true;
            if (this.cZM != null) {
                this.cZM.f(this.cZE);
            }
            this.MessageDelegator.bv(this.cZL.getGUID());
            this.cZL = null;
        }
    }

    private void Xv() {
        assert (!this.ServerObject);
        emh emh2 = (emh)this.MessageDelegator.ef(3341);
        emh2.ey(false);
        emh2.mP(false);
        emh2.b(false);
    }

    public boolean Xw() {
        return this.cZH;
    }

    public void dL(boolean bl2) {
        this.cZH = bl2;
    }

    public int Xx() {
        return this.acs;
    }

    public void jK(int n2) {
        this.acs = n2;
    }

    public bdf bu() {
        return this.nH;
    }

    public void b(bdf bdf2) {
        this.nH = bdf2;
    }

    public exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public double Xy() {
        return this.cZG;
    }

    public void P(double d2) {
        this.cZG = d2;
    }

    public SFVector3 Xz() {
        return this.cZC;
    }

    public void Z(SFVector3 sFVector3) {
        this.cZC = sFVector3;
    }

    public jei XA() {
        return this.cZD;
    }

    public void p(jei jei2) {
        this.cZD = jei2;
    }

    public SFVector3 XB() {
        return this.cZE;
    }

    public void aa(SFVector3 sFVector3) {
        this.cZE = sFVector3;
    }

    public jei XC() {
        return this.cZF;
    }

    public void q(jei jei2) {
        this.cZF = jei2;
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d2) {
        this.StartTime = d2;
    }

    public boolean isServerObject() {
        return this.ServerObject;
    }

    public void setServerObject(boolean bl2) {
        this.ServerObject = bl2;
    }

    public boolean XD() {
        return this.cZK;
    }

    public void dM(boolean bl2) {
        this.cZK = bl2;
    }
}

