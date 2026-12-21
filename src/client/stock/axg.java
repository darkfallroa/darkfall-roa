// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ModificationTypes;

public class axg
extends axn
implements ays {
    private int AttributeType = 0;
    private SFConstraintConstants$ModificationTypes hbk = null;
    private float gnw = 0.0f;
    private float hbl = 0.0f;
    private float hbm = 0.0f;

    public axg() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_MODIFICATION_CONSTRAINT;
    }

    public int cdo() {
        return this.AttributeType;
    }

    public void ani(int n) {
        this.AttributeType = n;
    }

    public SFConstraintConstants$ModificationTypes cec() {
        return this.hbk;
    }

    public void aaa(SFConstraintConstants$ModificationTypes modificationTypes) {
        this.hbk = modificationTypes;
    }

    public float ced() {
        return this.gnw;
    }

    public void aby(float f) {
        this.gnw = f;
    }

    public float cee() {
        return this.hbl;
    }

    public void abz(float f) {
        this.hbl = f;
    }

    public String getAttributeName() {
        assert (this.AttributeType > 0);
        return SFAttributeTypes.adx(this.AttributeType);
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        float f = this.hce.ioi().isy().gvx().adf(this.AttributeType);
        float f2 = this.hbm + this.gnw;
        float f3 = this.hbm + this.hbl;
        switch (this.hbk) {
            case DECREASE: {
                if (!(f < f3)) break;
                return false;
            }
            case INCREASE: {
                if (!(f > f2)) break;
                return false;
            }
            case WITHIN_RANGE: {
                if (f < f3) {
                    return false;
                }
                if (!(f > f2)) break;
                return false;
            }
        }
        return true;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axg axg2 = (axg)axn2;
        axg2.aaa(this.hbk);
        axg2.ani(this.AttributeType);
        axg2.aby(this.gnw);
        axg2.abz(this.hbl);
    }

    @Override
    public void cef() {
        assert (this.hbm == 0.0f);
        this.hbm = this.hce.ioi().isy().gvx().adf(this.AttributeType);
    }

    @Override
    public void ceg() {
        this.hbm = 0.0f;
    }
}

