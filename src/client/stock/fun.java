// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fun
extends ftr
implements ekp {
    public static final int aigj = 1;
    public static final int aigk = 2;
    public static final int aigl = 3;
    public static final int aigm = 4;
    public static final int aign = 5;
    public static final int cquk = 6;
    public static final int cqul = 7;
    public static final int cqum = 8;
    public static final int cqun = 9;
    public static final int cquo = 10;
    public static final int cqup = 11;
    public static final int cquq = 12;
    public static final int cqur = 13;
    public static final int cqus = 14;
    public int yzq = 0;
    public int nhn = -1;
    public SFGUID nvw;
    public SFGUID ili;
    public cej[] aigo;
    public int gdu = 0;
    public int aigp = 0;
    public float aigq;
    public SFGUID dqd;
    public int ork = -1;
    public int zah = -1;
    public int yzx = -1;
    public int SkillType = 0;
    public int afvc = -1;
    public int[] afvg = null;
    public int[] afvh = null;

    fun() {
        super(11781);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public static fun aaa(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        fun fun2 = (fun)ndj2.atl(11781);
        fun2.bfa(sFGUID);
        fun2.dqd = sFGUID2;
        fun2.nvw = sFGUID3;
        fun2.ili = sFGUID4;
        return fun2;
    }
}

