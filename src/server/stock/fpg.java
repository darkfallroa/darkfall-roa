// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fpg
extends lxm {
    private SFGUID L = null;
    private SFGUID bia = null;
    private int bib = -1;

    fpg() {
        super(18691);
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public int EB() {
        return this.bib;
    }

    public void ga(int n2) {
        this.bib = n2;
    }

    public SFGUID EC() {
        return this.bia;
    }

    public void bY(SFGUID sFGUID) {
        this.bia = sFGUID;
    }
}

