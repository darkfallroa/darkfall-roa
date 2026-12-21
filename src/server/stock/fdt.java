// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fdt
extends dox {
    public SFGUID kb;
    public SFGUID abX;
    public String abW;
    public euw fXT;
    public SFGUID eyG;

    private fdt() {
    }

    public fdt(fdy fdy2) {
        this.a(fdy2);
    }

    public fdy aNz() {
        fdy fdy2 = new fdy();
        fdy2.kb = this.kb;
        fdy2.abX = this.abX;
        fdy2.fXY = this.fXT.aIy();
        fdy2.abW = this.abW;
        fdy2.eyG = this.eyG;
        return fdy2;
    }

    private void a(fdy fdy2) {
        this.kb = fdy2.kb;
        this.abX = fdy2.abX;
        this.abW = fdy2.abW;
        this.fXT = new euw(fdy2.fXY);
        this.eyG = fdy2.eyG;
    }
}

