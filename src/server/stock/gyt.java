// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gyt
extends fse {
    private static final String hNV = "MouseXSensitivity";
    private static final String hNW = "MouseYSensitivity";
    private static final String hNX = "MouseYInvert";
    private static final String hNY = "JoystickXSensitivity";
    private static final String hNZ = "JoystickYSensitivity";
    private static final String hOa = "JoystickZSensitivity";
    private static final String hOb = "MouseSmoothingEnabled";
    private static final String hOc = "MouseSmoothingAmount";

    public gyt() {
        super(hdr.hUU);
    }

    public final hdr blT() {
        return (hdr)this.bLE();
    }

    public final bnf blU() {
        return (bnf)this.hx(hNV);
    }

    public final bnf blV() {
        return (bnf)this.hx(hNW);
    }

    public final lqt blW() {
        return (lqt)this.hx(hNX);
    }

    public final lqt blX() {
        return (lqt)this.hx(hOb);
    }

    public final bnf blY() {
        return (bnf)this.hx(hOc);
    }

    public final bnf blZ() {
        return (bnf)this.hx(hNY);
    }

    public final bnf bma() {
        return (bnf)this.hx(hNZ);
    }

    public final bnf bmb() {
        return (bnf)this.hx(hOa);
    }
}

