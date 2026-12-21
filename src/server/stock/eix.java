// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eix
extends aqs {
    SFGUID bT = null;
    boolean fog = true;

    public eix() {
        this.cd(4100);
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public boolean aDG() {
        return this.fog;
    }

    public void gW(boolean bl2) {
        this.fog = bl2;
    }
}

