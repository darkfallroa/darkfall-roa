// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class cjb
extends blv {
    public SFGUID RelationGUID = null;
    public SFGUID amv = null;
    public SFGUID amw = null;
    public boolean V = false;
    public boolean qH = false;

    private cjb() {
        super(768);
    }

    cjb(int n2) {
        super(n2);
    }

    public SFGUID jh() {
        return this.RelationGUID;
    }

    public void G(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public SFGUID vj() {
        return this.amv;
    }

    public void bh(SFGUID sFGUID) {
        this.amv = sFGUID;
    }

    public SFGUID vk() {
        return this.amw;
    }

    public void bi(SFGUID sFGUID) {
        this.amw = sFGUID;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public boolean aet() {
        return this.qH;
    }

    public void E(boolean bl2) {
        this.qH = bl2;
    }
}

