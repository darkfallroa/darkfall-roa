// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFVector3;

public class cri
extends cqy {
    private String gql = null;
    private SFRaceAlliance dnn = SFRaceAlliance.UNKNOWN;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private double qyr = 0.0;

    public cri() {
        super(false);
        this.ObjectType = 159;
        this.qvw = new cki(false);
    }

    public SFRaceAlliance eae() {
        return this.dnn;
    }

    public void aad(SFRaceAlliance sFRaceAlliance) {
        this.dnn = sFRaceAlliance;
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
                this.aad(SFRaceAlliance.getRaceAllianceFromOrdinal(((asn)asq2).Value));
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

