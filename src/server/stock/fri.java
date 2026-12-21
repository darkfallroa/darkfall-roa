// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fri {
    private SFVector3 cZC = null;
    private jei cZD = null;
    private SFVector3 cZE = null;
    private jei cZF = null;
    private double StartTime = 0.0;
    private double cZG = 0.0;
    private izh dzH = null;
    private boolean cZH = false;
    private SFVector3 cZI = new SFVector3();
    private jei cZJ = new jei();
    private int acs = -1;
    private exv MessageDelegator = null;
    private boolean ServerObject = true;
    private boolean cZK = false;
    private boolean vJ = true;
    private gik gPX = null;

    public void cleanUp() {
        if (this.gPX != null) {
            this.gPX.cleanUp();
        }
    }

    public void a(String string, int n2, int n3, int n4) {
        assert (this.dzH != null);
        assert (this.MessageDelegator != null);
        this.gPX = new gik();
        this.gPX.ak(n3);
        this.gPX.al(n4);
        this.gPX.c(this.dzH);
        this.gPX.setMessageDelegator(this.MessageDelegator);
        this.gPX.v(string, n2);
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.dzH != null);
        assert (this.cZC != null);
        assert (this.cZD != null);
        assert (this.cZE != null);
        assert (this.cZF != null);
        assert (this.MessageDelegator != null);
        if (this.cZH) {
            return;
        }
        if (!this.dzH.isReadyToRun()) {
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
        assert (this.dzH != null);
        assert (this.cZC != null);
        assert (this.cZD != null);
        assert (this.cZE != null);
        assert (this.cZF != null);
        assert (this.MessageDelegator != null);
        mq mq2 = new mq(this.acs + 2, this.cZI, this.cZJ, true);
        aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.dzH.getGUID(), bvd.cVY);
        aqz2.RV = 4;
        aqz2.aQa = mq2;
        this.MessageDelegator.w(aqz2);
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
        this.dzH.u(this.cZI, this.cZJ);
    }

    private void v(SFGameTime sFGameTime) {
        if (this.vJ && this.gPX != null) {
            this.gPX.bJ(new SFVector3(this.cZE));
        }
        this.vJ = false;
        float f2 = (float)((sFGameTime.TotalTime - this.StartTime) / this.cZG);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            this.cZH = true;
            f2 = 1.0f;
            if (this.gPX != null) {
                this.gPX.f(this.cZE);
            }
        }
        SFVector3.lerpOut(this.cZC, this.cZE, f2, this.cZI);
        this.cZJ.c(this.cZD, this.cZF, f2);
        enl enl2 = (enl)this.MessageDelegator.a(1025, this.dzH.getGUID(), this.dzH.getGUID());
        enl2.qT(8);
        enl2.setPosition(this.cZI);
        enl2.setRotation(this.cZJ);
        this.dzH.receiveMessage(enl2);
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

    public izh aVP() {
        return this.dzH;
    }

    public void d(izh izh2) {
        this.dzH = izh2;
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

