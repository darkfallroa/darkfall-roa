// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class llj
extends ezg {
    private int lnl = 0;
    private boolean lnm = false;

    public int cnl() {
        return this.lnl;
    }

    public void Ls(int n2) {
        this.lnl = n2;
    }

    public boolean cnm() {
        return this.lnm;
    }

    public void oZ(boolean bl2) {
        this.lnm = bl2;
    }

    public boolean equals(Object object) {
        if (object instanceof llj) {
            llj llj2 = (llj)object;
            if (this.dzL != llj2.acb()) {
                return false;
            }
            if (this.lnl != llj2.cnl()) {
                return false;
            }
            return this.lnm == llj2.cnm();
        }
        return false;
    }

    @Override
    public boolean a(bga bga2) {
        assert (this.lnl > 0);
        azt azt2 = bga2.pg();
        if (azt2 == null) {
            return false;
        }
        switch (this.lnl) {
            case 1: {
                if (this.dzL) {
                    return this.lnm != azt2.brO;
                }
                return this.lnm == azt2.brO;
            }
            case 2: {
                if (this.dzL) {
                    return this.lnm != azt2.Hi();
                }
                return this.lnm == azt2.Hi();
            }
            case 3: {
                if (this.dzL) {
                    return this.lnm != azt2.brP;
                }
                return this.lnm == azt2.brP;
            }
            case 4: {
                if (this.dzL) {
                    return this.lnm != azt2.brQ;
                }
                return this.lnm == azt2.brQ;
            }
            case 5: {
                if (this.dzL) {
                    return this.lnm != azt2.brR;
                }
                return this.lnm == azt2.brR;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.lnl > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPhysicsStateRequirement: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" PhysicsStateRequirementType='");
        stringBuilder.append(bwm.jW(this.lnl));
        stringBuilder.append("' StateValue=");
        stringBuilder.append(this.lnm);
        return stringBuilder.toString();
    }

    @Override
    protected void a(ezg ezg2) {
        super.a(ezg2);
        llj llj2 = (llj)ezg2;
        llj2.Ls(this.lnl);
        llj2.oZ(this.lnm);
    }
}

