// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;

public class dhe
implements Comparable,
IPersistable {
    public static final dhe eqZ = new dhe("Helvetica", 12, 400, false);
    public static final xr bK = xr.Xf;
    public static final IPersistor Persistor = new icc();
    public final String era;
    public final int erb;
    public final int erc;
    public final boolean erd;

    public dhe(String string, int n2, int n3, boolean bl2) {
        this.era = string;
        this.erb = n2;
        this.erc = n3;
        this.erd = bl2;
    }

    public final boolean b(String string, int n2, int n3, boolean bl2) {
        return string.equals(this.era) && n2 == this.erb && n3 == this.erc && bl2 == this.erd;
    }

    public final boolean c(dhe dhe2) {
        return this.b(dhe2.era, dhe2.erb, dhe2.erc, dhe2.erd);
    }

    public int hashCode() {
        return this.era.hashCode() ^ this.erb ^ this.erc ^ (this.erd ? 1231 : 1237);
    }

    public boolean equals(Object object) {
        if (object instanceof dhe) {
            return this.c((dhe)object);
        }
        assert (false);
        return false;
    }

    public String toString() {
        return "[" + this.era + " " + this.erb + " pt, Weight=" + this.erc + (this.erd ? ", italic" : "") + "]";
    }

    public int d(dhe dhe2) {
        int n2 = this.era.compareTo(dhe2.era);
        if (n2 == 0) {
            n2 = dhe2.erb - this.erb;
        }
        if (n2 == 0) {
            n2 = dhe2.erc - this.erc;
        }
        if (n2 == 0) {
            n2 = (dhe2.erd ? 1 : 0) - (this.erd ? 1 : 0);
        }
        return n2;
    }
}

