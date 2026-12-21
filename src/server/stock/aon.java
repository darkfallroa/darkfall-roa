// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class aon
extends eon {
    public static int aMj = 1;
    public static int aMk = 2;
    public int aMl = 0;
    public SFGUID bT = null;

    aon() {
        super(1027);
    }

    public int AF() {
        return this.aMl;
    }

    public void eE(int n2) {
        this.aMl = n2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }
}

