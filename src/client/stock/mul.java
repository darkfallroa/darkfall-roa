// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class mul
implements Comparable {
    protected int hig = -1;
    private String bnhy = "";
    private String akaw = "";
    private List bnhz = ner.dwb(5);
    private List bnia = null;

    public int chz() {
        return this.hig;
    }

    public void aor(int n) {
        this.hig = n;
    }

    public String rqi() {
        return this.bnhy;
    }

    public void bmz(String string) {
        this.bnhy = string;
    }

    public String lot() {
        return this.akaw;
    }

    public void awn(String string) {
        this.akaw = string;
    }

    public void bna(String string) {
        this.bnhy = this.bnhy + string;
    }

    public void bnb(String string) {
        this.akaw = this.akaw + string;
    }

    public void aaa(muo muo2) {
        assert (muo2 != null);
        assert (muo2.rqq() > 0);
        assert (muo2.rqr() != null);
        assert (muo2.rqs() != null);
        this.bnhz.add(muo2);
    }

    public void aab(muo muo2) {
        assert (muo2 != null);
        assert (muo2.rqq() > 0);
        assert (muo2.rqr() != null);
        assert (muo2.rqs() != null);
        if (this.bnia == null) {
            this.bnia = ner.dwb(2);
        }
        this.bnia.add(muo2);
    }

    public List rqj() {
        return this.bnhz;
    }

    public List rqk() {
        return this.bnia;
    }

    public String cia() {
        return null;
    }

    public int compareTo(Object object) {
        if (object instanceof mul) {
            mul mul2 = (mul)object;
            if (this.hig < mul2.chz()) {
                return -1;
            }
            if (this.hig > mul2.chz()) {
                return 1;
            }
            return 0;
        }
        return -1;
    }

    public boolean equals(Object object) {
        if (object instanceof mul) {
            mul mul2 = (mul)object;
            return mul2.chz() == this.hig;
        }
        return false;
    }

    public String toString() {
        return "SFFunctionCode: Function='" + this.cia() + "' " + this.bnhy;
    }
}

