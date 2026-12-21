// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fub
extends ftr
implements ekp {
    public static final int aifo = 1;
    public static final int aifp = 2;
    public static final int aifq = 3;
    public static final int aifr = 4;
    public static final int aifs = 5;
    public int nhn = -1;
    public int afnn = 0;
    public int aift = -1;
    public String aifu = null;
    public String ResourceName = null;
    public int aifv = -1;
    public dug zhg;
    public SFGUID ili = null;
    public int aifw = -1;

    public void aaa(fub fub2) {
        this.nhn = fub2.nhn;
        this.afnn = fub2.afnn;
        this.aift = fub2.aift;
        this.aifu = fub2.aifu;
        this.ResourceName = fub2.ResourceName;
        this.aifv = fub2.aifv;
        this.zhg = fub2.zhg;
        this.ili = fub2.ili;
        this.aifw = fub2.aifw;
    }

    @Deprecated
    private fub() {
        super(0);
    }

    protected fub(int n) {
        super(n);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

