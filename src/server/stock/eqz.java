// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import java.io.OutputStream;

public class eqz {
    public static final int fxR = 1;
    public static final int fxS = 2;
    public static final int NETWORK = 3;
    public static final int fxT = 4;
    public static final int fxU = 5;
    private gpv fxV = null;
    private cff fxW = null;
    private dhu fxX = null;
    private jkp fxY = null;
    private die fxZ = null;

    public eqz() {
        try {
            this.aHu();
        }
        catch (axe axe2) {
            System.out.println("SFResourceException: " + axe2);
        }
    }

    void aHu() {
        this.fxV = new gpv();
        this.fxW = new cff();
        this.fxX = new dhu();
        this.fxY = new jkp();
        this.fxZ = new die();
    }

    Object rr(int n2) {
        return null;
    }

    InputStream s(String string, int n2) {
        switch (n2) {
            case 1: {
                return this.fxZ.dh(string);
            }
            case 2: {
                return this.fxV.dh(string);
            }
            case 3: {
                return this.fxY.dh(string);
            }
        }
        return null;
    }

    OutputStream t(String string, int n2) {
        return null;
    }

    void xc() {
        this.fxY.xc();
    }
}

