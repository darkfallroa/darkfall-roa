// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kyt
extends czk {
    private String fG = null;
    private String dYY = null;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;
    private double kQa = 0.0;

    public kyt() {
        super(false);
        this.ObjectType = 100;
        this.eiv = new cjd(false);
    }

    public String bAH() {
        return this.dYY;
    }

    public void jF(String string) {
        this.dYY = string;
        if (this.MessageDelegator != null) {
            this.kQa = this.MessageDelegator.yx().TotalTime;
        }
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        this.fG = string;
        if (this.MessageDelegator != null) {
            this.kQa = this.MessageDelegator.yx().TotalTime;
        }
    }

    public SFVector3 zl() {
        return this.aHb;
    }

    public void E(SFVector3 sFVector3) {
        this.aHb = sFVector3;
    }

    public float zn() {
        return this.aHc;
    }

    public void bp(float f2) {
        this.aHc = f2;
    }

    public double cix() {
        return this.kQa;
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 3: {
                this.bp(((cho)enm2).Value);
                break;
            }
            case 4: {
                this.jF(((cho)enm2).Value);
                break;
            }
            case 5: {
                this.E(((gne)enm2).blw);
                break;
            }
            case 6: {
                this.bp(((fmq)enm2).ake);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    @Override
    protected void q() {
        super.q();
    }
}

