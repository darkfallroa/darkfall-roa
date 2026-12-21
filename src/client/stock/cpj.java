// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;

public class cpj {
    private SFPaperdollConstants$MaterialPriorityLevels qnw = SFPaperdollConstants$MaterialPriorityLevels.HEAD_NAKED;
    private cpi qnx = null;
    private cpz qny = null;
    private dyy qnz = null;
    private cpb qoa = null;

    public SFPaperdollConstants$MaterialPriorityLevels gre() {
        return this.qnw;
    }

    public void aaa(SFPaperdollConstants$MaterialPriorityLevels sFPaperdollConstants$MaterialPriorityLevels) {
        assert (sFPaperdollConstants$MaterialPriorityLevels != null);
        this.qnw = sFPaperdollConstants$MaterialPriorityLevels;
    }

    public cpi grf() {
        return this.qnx;
    }

    public void aab(cpi cpi2) {
        assert (cpi2 != null);
        this.qnx = cpi2;
    }

    public cpz grg() {
        return this.qny;
    }

    public void aaa(cpz cpz2) {
        assert (cpz2 != null);
        this.qny = cpz2;
    }

    public dyy grh() {
        return this.qnz;
    }

    public void aaa(dyy dyy2) {
        this.qnz = dyy2;
    }

    public cpb gri() {
        return this.qoa;
    }

    public void aaa(cpb cpb2) {
        this.qoa = cpb2;
    }

    public cpj grj() {
        cpj cpj2 = new cpj();
        cpj2.aaa(this.qnw);
        cpj2.aab(this.qnx.grc());
        cpj2.aaa(this.qny.gua());
        if (this.qnz != null) {
            cpj2.aaa(this.qnz.kfa());
        }
        cpj2.aaa(this.qoa);
        return cpj2;
    }

    public boolean equals(Object object) {
        assert (this.qnx != null);
        assert (this.qny != null);
        assert (this.qnx.gra() == this.qny.gra());
        if (object instanceof cpj) {
            cpj cpj2 = (cpj)object;
            if (cpj2.gre().getValue() != this.qnw.getValue()) {
                return false;
            }
            if (!cpj2.grf().equals(this.qnx)) {
                return false;
            }
            return cpj2.grg().equals(this.qny);
        }
        return false;
    }

    public int gra() {
        assert (this.qnx != null);
        assert (this.qny != null);
        assert (this.qnx.gra() == this.qny.gra());
        return this.qnx.gra();
    }

    public void aac(cpi cpi2) {
        assert (this.qnx != null);
        assert (cpi2 != null);
        cpi cpi3 = this.qnx;
        this.qnx = cpi2;
    }

    public void aab(cpz cpz2) {
        assert (this.qny != null);
        assert (cpz2 != null);
        cpz cpz3 = this.qny;
        this.qny = cpz2;
    }

    public void reset() {
        this.qnw = SFPaperdollConstants$MaterialPriorityLevels.HEAD_NAKED;
        this.qnx = null;
        this.qny = null;
        this.qnz = null;
        this.qoa = null;
    }

    public void bgu(int n) {
        assert (n >= 0);
        assert (this.qnx != null);
        assert (this.qny != null);
        this.qnx.bgu(n);
        this.qny.bgu(n);
    }

    public String toString() {
        assert (this.qnw != null);
        assert (this.qnx != null);
        assert (this.qny != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMaterialShaderPair:");
        stringBuilder.append(" PriorityLevel='");
        stringBuilder.append(this.qnw.name());
        stringBuilder.append("' ");
        if (this.qnx == null) {
            stringBuilder.append("MaterialItem=null");
        } else {
            stringBuilder.append(this.qnx);
        }
        stringBuilder.append(" ");
        if (this.qny == null) {
            stringBuilder.append("ShaderItem=null");
        } else {
            stringBuilder.append(this.qny);
        }
        return stringBuilder.toString();
    }
}

