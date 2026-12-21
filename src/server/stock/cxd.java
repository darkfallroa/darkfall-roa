// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class cxd
extends jad {
    public SFGUID bT = null;

    cxd() {
        this.cd(1024);
    }

    public void a(cxd cxd2) {
        this.bT = cxd2.bT;
        super.e(cxd2);
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public SFGUID aj() {
        return this.bT;
    }
}

