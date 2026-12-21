// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.util.SFGUID;

public final class rnj {
    public static final int coov = 100;
    public static final double coow = 7200.0;
    private static final double coox = 1.0E-6;
    private final int cooy;
    private final double cooz;
    private final Map copa = ner.rzk();

    public rnj() {
        this(100, 7200.0);
    }

    public rnj(int n, double d) {
        assert (n > 0);
        assert (d > 0.0);
        this.cooy = n;
        this.cooz = (double)n / d;
    }

    public int xfq() {
        return this.cooy;
    }

    public boolean aaa(SFGUID sFGUID, int n, double d) {
        rnl rnl2 = new rnl(sFGUID, n);
        rnk rnk2 = (rnk)this.copa.get(rnl2);
        if (rnk2 == null) {
            rnk2 = new rnk(this.cooy, d);
            this.copa.put(rnl2, rnk2);
        }
        this.aaa(rnk2, d);
        if (rnk2.copc + 1.0E-6 < 1.0) {
            return false;
        }
        rnk2.copc = Math.max(0.0, rnk2.copc - 1.0);
        return true;
    }

    public int aab(SFGUID sFGUID, int n, double d) {
        rnk rnk2 = (rnk)this.copa.get(new rnl(sFGUID, n));
        if (rnk2 == null) {
            return this.cooy;
        }
        this.aaa(rnk2, d);
        return (int)Math.floor(rnk2.copc + 1.0E-6);
    }

    public int amt(double d) {
        int n = 0;
        Iterator iterator = this.copa.values().iterator();
        while (iterator.hasNext()) {
            rnk rnk2 = (rnk)iterator.next();
            this.aaa(rnk2, d);
            if (!(rnk2.copc + 1.0E-6 >= (double)this.cooy)) continue;
            iterator.remove();
            ++n;
        }
        return n;
    }

    public int size() {
        return this.copa.size();
    }

    private void aaa(rnk rnk2, double d) {
        if (d <= rnk2.nly) {
            return;
        }
        rnk2.copc = Math.min((double)this.cooy, rnk2.copc + (d - rnk2.nly) * this.cooz);
        rnk2.nly = d;
    }
}

