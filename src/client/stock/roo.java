// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class roo {
    public final int cpgl;
    public final String cpgm;
    public final SFGUID cpgn;

    roo(int n, String string, SFGUID sFGUID) {
        this.cpgl = n;
        this.cpgm = string;
        this.cpgn = sFGUID;
    }

    public boolean bwu(SFGUID sFGUID) {
        return this.cpgn != null && sFGUID != null && this.cpgn.equals(sFGUID);
    }
}

