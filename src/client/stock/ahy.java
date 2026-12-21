// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ahy {
    private ahv[] dmr = null;

    public ahy() {
        this.dmr = new ahv[0];
    }

    public ahy(ahv[] ahvArray) {
        assert (ahvArray != null);
        this.dmr = ahvArray;
    }

    public final ahv[] atv() {
        return this.dmr;
    }

    public final void aaa(ahv ahv2) {
        if (ahv2 == null) {
            return;
        }
        if (this.aab(ahv2)) {
            return;
        }
        ahv[] ahvArray = new ahv[this.dmr.length + 1];
        System.arraycopy(this.dmr, 0, ahvArray, 0, this.dmr.length);
        ahvArray[ahvArray.length - 1] = ahv2;
        this.dmr = ahvArray;
    }

    public final boolean aab(ahv ahv2) {
        assert (this.dmr != null);
        int n = this.dmr.length;
        for (int i = 0; i < n; ++i) {
            if (!this.dmr[i].equals(ahv2)) continue;
            return true;
        }
        return false;
    }

    public final boolean aaa(ahy ahy2) {
        assert (this.dmr != null);
        assert (ahy2 != null);
        assert (ahy2.atv() != null);
        if (this.dmr.length == 0) {
            return true;
        }
        int n = ahy2.atv().length;
        for (int i = 0; i < n; ++i) {
            if (!this.aab(ahy2.atv()[i])) continue;
            return true;
        }
        return false;
    }

    public final String toString() {
        assert (this.dmr != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        int n = this.dmr.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.dmr[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

