// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ffh {
    public static final int gaI = 1;
    public static final int gaJ = 2;
    public static final int gaK = 4;
    public final int gaL;
    public final int lb;
    public final int gaM;
    public final int gaN;

    public ffh(int n2, int n3, int n4, int n5) {
        this.gaL = n2;
        this.lb = n3;
        this.gaM = n4;
        this.gaN = n5;
    }

    public ffh(ffh ffh2) {
        this(ffh2.gaL, ffh2.lb, ffh2.gaM, ffh2.gaN);
    }

    public int aOi() {
        return this.gaL;
    }

    public int getScanCode() {
        return this.lb;
    }

    public int getModifiers() {
        return this.gaM;
    }

    public int aOj() {
        return this.gaN;
    }

    public boolean isAltDown() {
        return (this.gaM & 1) != 0;
    }

    public boolean isShiftDown() {
        return (this.gaM & 4) != 0;
    }

    public boolean aOk() {
        return (this.gaM & 2) != 0;
    }

    public boolean aOl() {
        return (this.gaL & 4) == 4;
    }

    public boolean aOm() {
        return (this.gaL & 1) == 1;
    }

    public boolean aOn() {
        return (this.gaL & 2) == 2;
    }

    public boolean b(ffh ffh2) {
        return this.gaL == ffh2.gaL && this.lb == ffh2.lb && this.gaM == ffh2.gaM && this.gaN == ffh2.gaN;
    }

    public String toString() {
        return "{" + super.toString() + " " + ffh.sV(this.gaL) + ", Scancode=" + eaq.pM(this.lb) + ", " + jym.getName(this.gaM) + ", Modifiers=" + jym.getName(this.gaM) + ", DeviceObjectID=" + this.gaN + "}";
    }

    public boolean equals(Object object) {
        if (object instanceof ffh) {
            return this.b((ffh)object);
        }
        return false;
    }

    public static final String sV(int n2) {
        switch (n2) {
            case 1: {
                return "KEYSTATE_PRESSED";
            }
            case 2: {
                return "KEYSTATE_STILL_PRESSED";
            }
            case 4: {
                return "KEYSTATE_RELEASED";
            }
        }
        return "KEYSTATE unknown (" + n2 + ")";
    }
}

