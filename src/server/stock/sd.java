// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;

public class sd {
    private SFPaperdollConstants$MaterialPriorityLevels NH = SFPaperdollConstants$MaterialPriorityLevels.HEAD_NAKED;
    private cc NI = null;
    private ksa NJ = null;
    private aca NK = null;
    private jno NL = null;

    public SFPaperdollConstants$MaterialPriorityLevels mY() {
        return this.NH;
    }

    public void a(SFPaperdollConstants$MaterialPriorityLevels sFPaperdollConstants$MaterialPriorityLevels) {
        assert (sFPaperdollConstants$MaterialPriorityLevels != null);
        this.NH = sFPaperdollConstants$MaterialPriorityLevels;
    }

    public cc mZ() {
        return this.NI;
    }

    public void b(cc cc2) {
        assert (cc2 != null);
        this.NI = cc2;
    }

    public ksa na() {
        return this.NJ;
    }

    public void a(ksa ksa2) {
        assert (ksa2 != null);
        this.NJ = ksa2;
    }

    public aca nb() {
        return this.NK;
    }

    public void a(aca aca2) {
        this.NK = aca2;
    }

    public jno nc() {
        return this.NL;
    }

    public void a(jno jno2) {
        this.NL = jno2;
    }

    public sd nd() {
        sd sd2 = new sd();
        sd2.a(this.NH);
        sd2.b(this.NI.aS());
        sd2.a(this.NJ.cfM());
        if (this.NK != null) {
            sd2.a(this.NK.rZ());
        }
        sd2.a(this.NL);
        return sd2;
    }

    public boolean equals(Object object) {
        assert (this.NI != null);
        assert (this.NJ != null);
        assert (this.NI.aQ() == this.NJ.aQ());
        if (object instanceof sd) {
            sd sd2 = (sd)object;
            if (sd2.mY().getValue() != this.NH.getValue()) {
                return false;
            }
            if (!sd2.mZ().equals(this.NI)) {
                return false;
            }
            return sd2.na().equals(this.NJ);
        }
        return false;
    }

    public int aQ() {
        assert (this.NI != null);
        assert (this.NJ != null);
        assert (this.NI.aQ() == this.NJ.aQ());
        return this.NI.aQ();
    }

    public void c(cc cc2) {
        assert (this.NI != null);
        assert (cc2 != null);
        cc cc3 = this.NI;
        this.NI = cc2;
    }

    public void b(ksa ksa2) {
        assert (this.NJ != null);
        assert (ksa2 != null);
        ksa ksa3 = this.NJ;
        this.NJ = ksa2;
    }

    public void reset() {
        this.NH = SFPaperdollConstants$MaterialPriorityLevels.HEAD_NAKED;
        this.NI = null;
        this.NJ = null;
        this.NK = null;
        this.NL = null;
    }

    public void p(int n2) {
        assert (n2 >= 0);
        assert (this.NI != null);
        assert (this.NJ != null);
        this.NI.p(n2);
        this.NJ.p(n2);
    }

    public String toString() {
        assert (this.NH != null);
        assert (this.NI != null);
        assert (this.NJ != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMaterialShaderPair:");
        stringBuilder.append(" PriorityLevel='");
        stringBuilder.append(this.NH.name());
        stringBuilder.append("' ");
        if (this.NI == null) {
            stringBuilder.append("MaterialItem=null");
        } else {
            stringBuilder.append(this.NI);
        }
        stringBuilder.append(" ");
        if (this.NJ == null) {
            stringBuilder.append("ShaderItem=null");
        } else {
            stringBuilder.append(this.NJ);
        }
        return stringBuilder.toString();
    }
}

