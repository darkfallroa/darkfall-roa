// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class bet
implements Comparable {
    public final gq cnO;
    public final String Name;
    public final String cnP;
    public final hbe LG;

    public bet(gq gq2, String string, String string2, hbe hbe2) {
        assert (gq2 != null);
        assert (string != null);
        assert (hbe2 != null);
        this.cnO = gq2;
        this.Name = string;
        this.cnP = string2;
        this.LG = hbe2;
    }

    public final hbe KQ() {
        String string = this.Name;
        if (this.Name.startsWith("a_")) {
            string = this.Name.substring(2);
        }
        string = string.replace('_', ' ');
        return new lns(string);
    }

    public final hbe KR() {
        return this.LG;
    }

    public final int d(bet bet2) {
        return this.Name.compareTo(bet2.Name);
    }

    public String toString() {
        return null;
    }
}

