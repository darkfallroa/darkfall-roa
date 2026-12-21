// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class zc
extends jad {
    public SFGUID bT = null;

    zc() {
        this.cd(3328);
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public void a(zc zc2) {
        this.bT = zc2.bT;
        super.e(zc2);
    }
}

