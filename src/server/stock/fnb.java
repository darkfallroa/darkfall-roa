// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class fnb
implements Comparable {
    protected int bt = -1;
    private String gja = "";
    private String eCZ = "";
    private List gjb = kvs.Il(5);
    private List gjc = null;

    public int getFunctionType() {
        return this.bt;
    }

    public void pA(int n2) {
        this.bt = n2;
    }

    public String aRh() {
        return this.gja;
    }

    public void jk(String string) {
        this.gja = string;
    }

    public String auj() {
        return this.eCZ;
    }

    public void gY(String string) {
        this.eCZ = string;
    }

    public void jl(String string) {
        this.gja = this.gja + string;
    }

    public void jm(String string) {
        this.eCZ = this.eCZ + string;
    }

    public void b(boo boo2) {
        assert (boo2 != null);
        assert (boo2.Ub() > 0);
        assert (boo2.Uc() != null);
        assert (boo2.Ud() != null);
        this.gjb.add(boo2);
    }

    public void c(boo boo2) {
        assert (boo2 != null);
        assert (boo2.Ub() > 0);
        assert (boo2.Uc() != null);
        assert (boo2.Ud() != null);
        if (this.gjc == null) {
            this.gjc = kvs.Il(2);
        }
        this.gjc.add(boo2);
    }

    public List aRi() {
        return this.gjb;
    }

    public List aRj() {
        return this.gjc;
    }

    public String getFunctionName() {
        return null;
    }

    public int compareTo(Object object) {
        if (object instanceof fnb) {
            fnb fnb2 = (fnb)object;
            if (this.bt < fnb2.getFunctionType()) {
                return -1;
            }
            if (this.bt > fnb2.getFunctionType()) {
                return 1;
            }
            return 0;
        }
        return -1;
    }

    public boolean equals(Object object) {
        if (object instanceof fnb) {
            fnb fnb2 = (fnb)object;
            return fnb2.getFunctionType() == this.bt;
        }
        return false;
    }

    public String toString() {
        return "SFFunctionCode: Function='" + this.getFunctionName() + "' " + this.gja;
    }
}

