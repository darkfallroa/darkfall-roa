// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

final class rnl {
    private final SFGUID copd;
    private final int cope;

    rnl(SFGUID sFGUID, int n) {
        this.copd = sFGUID;
        this.cope = n;
    }

    public int hashCode() {
        return this.copd.hashCode() * 31 + this.cope;
    }

    public boolean equals(Object object) {
        if (!(object instanceof rnl)) {
            return false;
        }
        rnl rnl2 = (rnl)object;
        return this.cope == rnl2.cope && this.copd.equals(rnl2.copd);
    }
}

