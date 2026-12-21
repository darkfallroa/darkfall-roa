// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import java.io.OutputStream;

public class lqv {
    public static final int beke = 1;
    public static final int bekf = 2;
    public static final int bekg = 3;
    public static final int bekh = 4;
    public static final int beki = 5;
    private lqt bekj = null;
    private lqw bekk = null;
    private lqs bekl = null;
    private lqx bekm = null;
    private lqz bekn = null;

    public lqv() {
        try {
            this.qmd();
        }
        catch (acq acq2) {
            System.out.println("SFResourceException: " + String.valueOf(acq2));
        }
    }

    void qmd() {
        this.bekj = new lqt();
        this.bekk = new lqw();
        this.bekl = new lqs();
        this.bekm = new lqx();
        this.bekn = new lqz();
    }

    Object dls(int n) {
        return null;
    }

    InputStream abc(String string, int n) {
        switch (n) {
            case 1: {
                return this.bekn.bfn(string);
            }
            case 2: {
                return this.bekj.bfn(string);
            }
            case 3: {
                return this.bekm.bfn(string);
            }
        }
        return null;
    }

    OutputStream abd(String string, int n) {
        return null;
    }

    void bgf() {
        this.bekm.bgf();
    }
}

