// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hma {
    private int ipa;
    private int ipb;
    private int ipc;
    private int ipd;
    public static final int ipe = 1;
    public static final int ipf = 2;
    public static final int ipg = 3;
    public static final int iph = 4;
    public static final int ipi = 5;

    public static final String getErrorMessage(int n2) {
        switch (n2) {
            case 1: {
                return "Invalid Operation";
            }
            case 2: {
                return "Access Denied";
            }
            case 3: {
                return "Already exists";
            }
            case 4: {
                return "Not Found";
            }
            case 5: {
                return "Not Online";
            }
        }
        return "<Unknown>";
    }

    public hma() {
    }

    public hma(int n2) {
        this.ipa = n2;
    }

    public hma(int n2, int n3) {
        this.ipa = n2;
        this.ipb = n3;
    }

    public hma(int n2, int n3, int n4) {
        this.ipa = n2;
        this.ipb = n3;
        this.ipc = n4;
    }

    public hma(int n2, int n3, int n4, int n5) {
        this.ipa = n2;
        this.ipb = n3;
        this.ipc = n4;
        this.ipd = n5;
    }

    public String getMessage() {
        return hma.getErrorMessage(this.ipa);
    }

    public int bsu() {
        return this.ipb;
    }

    public int bsv() {
        return this.ipc;
    }

    public int bsw() {
        return this.ipd;
    }

    public int bsx() {
        return this.ipa;
    }
}

