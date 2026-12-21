// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.crafting;

import spenefett.tools.crafting.SFFilterRule$AttributeConfigTypes;
import spenefett.util.SFGamelogicInfo;

public abstract class SFFilterRule {
    public int[] bnhr = null;
    public SFFilterRule$AttributeConfigTypes bnhs = null;
    public muj[] bnht = null;

    public final boolean duw(int n) {
        assert (n != 0);
        assert (this.bnht != null);
        int n2 = this.bnht.length;
        for (int i = 0; i < n2; ++i) {
            if (!this.bnht[i].duw(n)) continue;
            return true;
        }
        return false;
    }

    public final boolean dux(int n) {
        assert (n != 0);
        if (this.bnhr != null) {
            int n2 = this.bnhr.length;
            for (int i = 0; i < n2; ++i) {
                if (this.bnhr[i] != n) continue;
                return true;
            }
        }
        return false;
    }

    public final boolean rqd() {
        assert (this.bnht != null);
        int n = 0;
        int n2 = this.bnht.length;
        for (int i = 0; i < n2; ++i) {
            if (!this.bnht[i].bnhx) continue;
            ++n;
        }
        return n > 0;
    }

    public final boolean rqe() {
        assert (this.bnht != null);
        int n = this.bnht.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.bnht[i] instanceof muk)) continue;
            return true;
        }
        return false;
    }

    public final String duy(int n) {
        return SFGamelogicInfo.sby().dww(n);
    }

    public final int rqf() {
        assert (this.bnht != null);
        int n = 0;
        int n2 = this.bnht.length;
        for (int i = 0; i < n2; ++i) {
            if (!(this.bnht[i] instanceof muh)) continue;
            ++n;
        }
        return n;
    }

    public String toString() {
        int n;
        int n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExceptionResources=[");
        if (this.bnhr != null) {
            n2 = this.bnhr.length;
            for (n = 0; n < n2; ++n) {
                if (n > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append("'");
                stringBuilder.append(SFGamelogicInfo.sby().dww(this.bnhr[n]));
                stringBuilder.append("'");
            }
        }
        stringBuilder.append("] Properties=[");
        if (this.bnht != null) {
            n2 = this.bnht.length;
            for (n = 0; n < n2; ++n) {
                if (n > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append("'");
                stringBuilder.append(this.bnht[n].ccy());
                stringBuilder.append("'");
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

