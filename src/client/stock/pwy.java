// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class pwy {
    public static final int cbrv = 1;
    public static final int cbrw = 2;
    public static final int cbrx = 4;
    public final int cbry;
    public final int cbrz;
    public final int cbsa;
    public final int cbsb;

    public pwy(int n, int n2, int n3, int n4) {
        this.cbry = n;
        this.cbrz = n2;
        this.cbsa = n3;
        this.cbsb = n4;
    }

    public pwy(pwy pwy2) {
        this(pwy2.cbry, pwy2.cbrz, pwy2.cbsa, pwy2.cbsb);
    }

    public int ufw() {
        return this.cbry;
    }

    public int getScanCode() {
        return this.cbrz;
    }

    public int ufx() {
        return this.cbsa;
    }

    public int ufy() {
        return this.cbsb;
    }

    public boolean ufz() {
        return (this.cbsa & 1) != 0;
    }

    public boolean uga() {
        return (this.cbsa & 4) != 0;
    }

    public boolean ugb() {
        return (this.cbsa & 2) != 0;
    }

    public boolean ugc() {
        return (this.cbry & 4) == 4;
    }

    public boolean ugd() {
        return (this.cbry & 1) == 1;
    }

    public boolean uge() {
        return (this.cbry & 2) == 2;
    }

    public boolean aac(pwy pwy2) {
        return this.cbry == pwy2.cbry && this.cbrz == pwy2.cbrz && this.cbsa == pwy2.cbsa && this.cbsb == pwy2.cbsb;
    }

    public String toString() {
        return "{" + super.toString() + " " + pwy.eea(this.cbry) + ", Scancode=" + njk.dyb(this.cbrz) + ", " + pwz.dww(this.cbsa) + ", Modifiers=" + pwz.dww(this.cbsa) + ", DeviceObjectID=" + this.cbsb + "}";
    }

    public boolean equals(Object object) {
        if (object instanceof pwy) {
            return this.aac((pwy)object);
        }
        return false;
    }

    public static final String eea(int n) {
        switch (n) {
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
        return "KEYSTATE unknown (" + n + ")";
    }
}

