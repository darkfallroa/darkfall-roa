// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ModificationTypes;

public class dhp
extends lfn
implements anc {
    private int AttributeType = 0;
    private SFConstraintConstants$ModificationTypes erU = null;
    private float akd = 0.0f;
    private float erV = 0.0f;
    private float erW = 0.0f;

    public dhp() {
        this.kXG = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_MODIFICATION_CONSTRAINT;
    }

    public int DY() {
        return this.AttributeType;
    }

    public void fU(int n2) {
        this.AttributeType = n2;
    }

    public SFConstraintConstants$ModificationTypes aqb() {
        return this.erU;
    }

    public void a(SFConstraintConstants$ModificationTypes sFConstraintConstants$ModificationTypes) {
        this.erU = sFConstraintConstants$ModificationTypes;
    }

    public float aqc() {
        return this.akd;
    }

    public void eQ(float f2) {
        this.akd = f2;
    }

    public float aqd() {
        return this.erV;
    }

    public void eR(float f2) {
        this.erV = f2;
    }

    public String getAttributeName() {
        assert (this.AttributeType > 0);
        return nc.bg(this.AttributeType);
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        float f2 = this.ezX.aty().bWI().aup().q(this.AttributeType);
        float f3 = this.erW + this.akd;
        float f4 = this.erW + this.erV;
        switch (this.erU) {
            case DECREASE: {
                if (!(f2 < f4)) break;
                return false;
            }
            case INCREASE: {
                if (!(f2 > f3)) break;
                return false;
            }
            case WITHIN_RANGE: {
                if (f2 < f4) {
                    return false;
                }
                if (!(f2 > f3)) break;
                return false;
            }
        }
        return true;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        dhp dhp2 = (dhp)lfn2;
        dhp2.a(this.erU);
        dhp2.fU(this.AttributeType);
        dhp2.eQ(this.akd);
        dhp2.eR(this.erV);
    }

    @Override
    public void nz() {
        assert (this.erW == 0.0f);
        this.erW = this.ezX.aty().bWI().aup().q(this.AttributeType);
    }

    @Override
    public void nA() {
        this.erW = 0.0f;
    }
}

