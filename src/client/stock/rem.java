// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class rem
extends awo {
    public final aws cmdb;
    public final int AttributeType;
    private int cmdc;

    public rem(aws aws2, int n) {
        assert (aws2 != null);
        assert (n > 160);
        this.cmdb = aws2;
        this.AttributeType = n;
    }

    @Override
    public final awk ccx() {
        return this.cmdb;
    }

    @Override
    public final void aam(awk awk2) {
    }

    public final boolean equals(Object object) {
        if (object instanceof rem) {
            rem rem2 = (rem)object;
            return this.cmdb.cci().equals(rem2.cmdb.cci()) && this.AttributeType == rem2.AttributeType;
        }
        return false;
    }

    public final int hashCode() {
        return this.cmdb.cci().hashCode() * 31 + this.AttributeType;
    }

    private int wmm() {
        auw auw2 = this.cmdb.ane(this.AttributeType);
        if (!(auw2 instanceof aug)) {
            return 0;
        }
        afm afm2 = ((aug)auw2).bzx();
        if (afm2 instanceof afx) {
            return ((afx)afm2).aop();
        }
        if (afm2 instanceof afu) {
            return Math.round(((afu)afm2).aom());
        }
        return 0;
    }

    private void aak(int n, List list) {
        atn atn2 = new atn();
        atn2.dhv = this.AttributeType;
        atn2.goz = 8;
        atn2.Value = n;
        list.add(atn2);
        this.cmdc = n;
    }

    @Override
    public final void aax(List list) {
        this.aak(this.wmm(), list);
    }

    @Override
    public final void aac(int n, List list) {
        int n2 = this.wmm();
        if (n2 == this.cmdc) {
            return;
        }
        this.aak(n2, list);
        this.gzt = n;
    }

    public String toString() {
        return "SFStateObjectLinkToIntegerAttribute: SO=" + String.valueOf(this.cmdb.cci()) + " Attribute='" + SFAttributeTypes.adx(this.AttributeType) + "'";
    }
}

