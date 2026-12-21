// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public class cof
extends col {
    private int qkw = 0;
    private boolean qkx = false;

    public int gpp() {
        return this.qkw;
    }

    public void bgn(int n) {
        this.qkw = n;
    }

    public boolean gpq() {
        return this.qkx;
    }

    public void anv(boolean bl) {
        this.qkx = bl;
    }

    public boolean equals(Object object) {
        if (object instanceof cof) {
            cof cof2 = (cof)object;
            if (this.qjv != cof2.gpy()) {
                return false;
            }
            if (this.qkw != cof2.gpp()) {
                return false;
            }
            return this.qkx == cof2.gpq();
        }
        return false;
    }

    @Override
    public boolean aaa(cnx cnx2) {
        assert (this.qkw > 0);
        cod cod2 = cnx2.gmk();
        if (cod2 == null) {
            return false;
        }
        switch (this.qkw) {
            case 1: {
                if (this.qjv) {
                    return this.qkx != cod2.qkh;
                }
                return this.qkx == cod2.qkh;
            }
            case 2: {
                if (this.qjv) {
                    return this.qkx != cod2.goc();
                }
                return this.qkx == cod2.goc();
            }
            case 3: {
                if (this.qjv) {
                    return this.qkx != cod2.qki;
                }
                return this.qkx == cod2.qki;
            }
            case 4: {
                if (this.qjv) {
                    return this.qkx != cod2.qkj;
                }
                return this.qkx == cod2.qkj;
            }
            case 5: {
                if (this.qjv) {
                    return this.qkx != cod2.qkk;
                }
                return this.qkx == cod2.qkk;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.qkw > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPhysicsStateRequirement: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" PhysicsStateRequirementType='");
        stringBuilder.append(SFObjectStateConstants.bgi(this.qkw));
        stringBuilder.append("' StateValue=");
        stringBuilder.append(this.qkx);
        return stringBuilder.toString();
    }

    @Override
    protected void aaa(col col2) {
        super.aaa(col2);
        cof cof2 = (cof)col2;
        cof2.bgn(this.qkw);
        cof2.anv(this.qkx);
    }
}

