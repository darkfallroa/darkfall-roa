// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fgs
extends fgl {
    private SFGUID jmw = null;
    private SFGUID ahit = null;
    private int ahiu = -1;

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public SFGUID kzm() {
        return this.ahit;
    }

    public void bhd(SFGUID sFGUID) {
        this.ahit = sFGUID;
    }

    public int kzn() {
        return this.ahiu;
    }

    public void cmx(int n) {
        this.ahiu = n;
    }

    fgs() {
        super(20025);
    }
}

