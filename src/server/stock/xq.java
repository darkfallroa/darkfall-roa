// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class xq {
    private exv MessageDelegator = null;
    private adc Xb = null;
    private float Xc = 0.0f;
    private SFGUID Xd = null;
    private double Xe = -1.0;

    public void doTick(SFGameTime sFGameTime) {
        if (this.Xe > sFGameTime.TotalTime) {
            return;
        }
        this.Xc += this.Xb.tG();
        if (this.Xc > this.Xb.tK()) {
            this.Xc = this.Xb.tK();
        }
        this.Xe = sFGameTime.TotalTime + 1.0;
    }

    private boolean aq(float f2) {
        if (f2 <= 0.0f) {
            return false;
        }
        return !(this.Xc < 1.0f);
    }

    private int cw(int n2) {
        if ((float)n2 > this.Xc) {
            n2 = (int)this.Xc;
            this.Xc = 0.0f;
            return n2;
        }
        this.Xc -= (float)n2;
        return n2;
    }

    public void a(lnj lnj2) {
        jzx jzx2 = (jzx)this.MessageDelegator.a(19461, this.Xd, lnj2.cC());
        this.MessageDelegator.a(lnj2, jzx2);
        float f2 = lnj2.SkillLevel / 100.0f;
        jzx2.jXn = this.ar(f2);
        if (jzx2.jXn != null) {
            jzx2.jXo = this.as(f2);
        }
        this.MessageDelegator.w(jzx2);
    }

    public ft ar(float f2) {
        if (!this.aq(f2)) {
            return null;
        }
        float f3 = 0.5f + 0.5f * (float)Math.random();
        float f4 = this.Xb.tF() * f2 * f3;
        int n2 = (int)Math.ceil(f4);
        if (n2 < 1) {
            return null;
        }
        int n3 = this.Xb.tD();
        if (n3 <= 0) {
            return null;
        }
        if ((n2 = this.cw(n2)) < 1) {
            return null;
        }
        ft ft2 = new ft();
        ft2.jW = n2;
        ft2.ResourceType = n3;
        return ft2;
    }

    public ft as(float f2) {
        if (!this.aq(f2)) {
            return null;
        }
        if ((double)this.Xb.tH() < Math.random()) {
            return null;
        }
        if (this.Xb.tI().isEmpty()) {
            return null;
        }
        int n2 = (int)((double)this.Xb.tI().size() * Math.random());
        assert (n2 < this.Xb.tI().size());
        if (n2 >= this.Xb.tI().size()) {
            n2 = this.Xb.tI().size() - 1;
        }
        int n3 = (Integer)this.Xb.tI().get(n2);
        assert (n3 > 0);
        float f3 = 0.5f + 0.5f * (float)Math.random();
        float f4 = this.Xb.tJ() * f2 * f3;
        int n4 = (int)Math.ceil(f4);
        if (n4 < 1) {
            return null;
        }
        ft ft2 = new ft();
        ft2.jW = n4;
        ft2.ResourceType = n3;
        return ft2;
    }

    public SFGUID pR() {
        return this.Xd;
    }

    public void aw(SFGUID sFGUID) {
        this.Xd = sFGUID;
    }

    public exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public adc pS() {
        return this.Xb;
    }

    public void a(adc adc2) {
        assert (adc2 != null);
        this.Xb = adc2;
        this.Xc = this.Xb.tE();
    }

    public float pT() {
        return this.Xc;
    }
}

