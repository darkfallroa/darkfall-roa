// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bns {
    private int lit;
    private int liu;
    private int liv;
    private int liw;
    public static final int lix = 1;
    public static final int liy = 2;
    public static final int liz = 3;
    public static final int lja = 4;
    public static final int ljb = 5;

    public static final String avc(int n) {
        switch (n) {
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

    public bns() {
    }

    public bns(int n) {
        this.lit = n;
    }

    public bns(int n, int n2) {
        this.lit = n;
        this.liu = n2;
    }

    public bns(int n, int n2, int n3) {
        this.lit = n;
        this.liu = n2;
        this.liv = n3;
    }

    public bns(int n, int n2, int n3, int n4) {
        this.lit = n;
        this.liu = n2;
        this.liv = n3;
        this.liw = n4;
    }

    public String getMessage() {
        return bns.avc(this.lit);
    }

    public int egh() {
        return this.liu;
    }

    public int egi() {
        return this.liv;
    }

    public int egj() {
        return this.liw;
    }

    public int egk() {
        return this.lit;
    }
}

