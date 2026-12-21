// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;

public class kbp
implements Comparable,
IPersistable {
    public static final kbp axjx = new kbp("Helvetica", 12, 400, false);
    public static final hhq axjy = hhq.akxy;
    public static final IPersistor axjz = new kbq();
    public final String axka;
    public final int axkb;
    public final int axkc;
    public final boolean axkd;

    public kbp(String string, int n, int n2, boolean bl) {
        this.axka = string;
        this.axkb = n;
        this.axkc = n2;
        this.axkd = bl;
    }

    public final boolean aab(String string, int n, int n2, boolean bl) {
        return string.equals(this.axka) && n == this.axkb && n2 == this.axkc && bl == this.axkd;
    }

    public final boolean aac(kbp kbp2) {
        return this.aab(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd);
    }

    public int hashCode() {
        return this.axka.hashCode() ^ this.axkb ^ this.axkc ^ (this.axkd ? 1231 : 1237);
    }

    public boolean equals(Object object) {
        if (object instanceof kbp) {
            return this.aac((kbp)object);
        }
        assert (false);
        return false;
    }

    public String toString() {
        return "[" + this.axka + " " + this.axkb + " pt, Weight=" + this.axkc + (this.axkd ? ", italic" : "") + "]";
    }

    public int aad(kbp kbp2) {
        int n = this.axka.compareTo(kbp2.axka);
        if (n == 0) {
            n = kbp2.axkb - this.axkb;
        }
        if (n == 0) {
            n = kbp2.axkc - this.axkc;
        }
        if (n == 0) {
            n = (kbp2.axkd ? 1 : 0) - (this.axkd ? 1 : 0);
        }
        return n;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aad((kbp)object);
    }
}

