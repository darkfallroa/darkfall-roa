// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class crg
extends cqy {
    private String gql = null;
    private String gqm = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private double qyr = 0.0;

    public crg() {
        super(false);
        this.ObjectType = 100;
        this.qvw = new cki(false);
    }

    public String gxr() {
        return this.gqm;
    }

    public void aew(String string) {
        this.gqm = string;
        if (this.MessageDelegator != null) {
            this.qyr = this.MessageDelegator.fcs().TotalTime;
        }
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
        if (this.MessageDelegator != null) {
            this.qyr = this.MessageDelegator.fcs().TotalTime;
        }
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public float dxb() {
        return this.gqo;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    public double gxs() {
        return this.qyr;
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                this.aev(((asu)asq2).Value);
                break;
            }
            case 4: {
                this.aew(((asu)asq2).Value);
                break;
            }
            case 5: {
                this.abs(((asw)asq2).czi);
                break;
            }
            case 6: {
                this.abo(((ask)asq2).cxp);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    @Override
    public void gwm() {
        super.gwm();
    }
}

