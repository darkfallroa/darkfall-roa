// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bxa
extends fbv
implements hbm {
    private int bu = -1;
    private SFGUID ddB = null;
    private lwh ddC = null;

    bxa() {
        super(19202);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID Yq() {
        return this.ddB;
    }

    public void dS(SFGUID sFGUID) {
        this.ddB = sFGUID;
    }

    public lwh Yr() {
        return this.ddC;
    }

    public void a(lwh lwh2) {
        this.ddC = lwh2;
    }
}

