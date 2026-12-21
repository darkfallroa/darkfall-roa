// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hgh
extends hge {
    public static int akpz = 1;
    public static int akqa = 2;
    public static int akqb = 3;
    public static int akqc = 4;
    public static int akqd = 5;
    private int akqe = 0;
    private SFGUID akqf = null;
    private String akqg = null;

    hgh() {
        super(4100);
    }

    public int lsl() {
        return this.akqe;
    }

    public void cvm(int n) {
        this.akqe = n;
    }

    public SFGUID lsm() {
        return this.akqf;
    }

    public void bjr(SFGUID sFGUID) {
        this.akqf = sFGUID;
    }

    public String lsn() {
        return this.akqg;
    }

    public void awu(String string) {
        this.akqg = string;
    }
}

