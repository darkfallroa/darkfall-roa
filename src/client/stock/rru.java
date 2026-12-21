// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rru {
    public static final String cqjc = "se_rune_glyph_hum";
    public static final String cqjd = "se_rune_altar_beam_hum";
    public static final String cqje = "se_rune_glyph_strain_1";
    public static final String cqjf = "se_rune_glyph_strain_2";
    public static final String cqjg = "se_rune_glyph_strain_3";
    public static final String cqjh = "se_rune_battle_start";
    public static final String cqji = "se_rune_altar_captured";
    public static final String cqjj = "se_rune_strain_surge";
    public static final String cqjk = "se_rune_glyph_conquered";
    public static final String cqjl = "se_rune_glyph_defended";
    public static final int cqjm = 0;
    public static final int cqjn = 1;
    public static final int cqjo = 2;
    public static final int cqjp = 3;
    public static final int cqjq = 4;
    public static final int cqjr = 5;
    public static final int cqjs = 6;
    public static final int cqjt = 7;
    public static final int cqju = 8;
    public static final int cqjv = 9;
    public static final int cqjw = 10;
    private static final String[] cqjx = new String[]{"se_rune_glyph_hum", "se_rune_altar_beam_hum", "se_rune_glyph_strain_1", "se_rune_glyph_strain_2", "se_rune_glyph_strain_3", "se_rune_battle_start", "se_rune_altar_captured", "se_rune_strain_surge", "se_rune_glyph_conquered", "se_rune_glyph_defended"};
    public static final int cqjy = 1;
    public static final int cqjz = 2;
    public static final int cqka = 4;
    public static final int cqkb = 8;
    public static final int cqkc = 50;
    public static final int cqkd = 25;
    public static final int cqke = 2;

    private rru() {
    }

    public static String fkk(int n) {
        return n >= 0 && n < cqjx.length ? cqjx[n] : null;
    }

    public static boolean aaa(boolean bl, rqy rqy2) {
        return bl;
    }

    public static boolean aac(rqy rqy2, int n) {
        return rpx.aab(rqy2, n) != 0;
    }

    public static boolean aad(rqy rqy2) {
        if (rqy2 == null) {
            return false;
        }
        int n = rqy2.ele();
        return n == 2 || n == 3;
    }

    public static boolean aae(rqy rqy2) {
        return rru.aad(rqy2) && rqy2.xov() != 0 && !rqy2.xow() && rqy2.xpc() < 0.0 && rqy2.xpa() > 0;
    }

    public static int aad(rqy rqy2, int n) {
        if (!rru.aae(rqy2)) {
            return 0;
        }
        return rru.aaf(rqy2, n);
    }

    public static int aae(rqy rqy2, int n) {
        if (!rru.aad(rqy2) || rqy2.xpa() <= 0) {
            return 0;
        }
        return rru.aaf(rqy2, n);
    }

    private static int aaf(rqy rqy2, int n) {
        int n2 = rru.aag(rqy2, 0);
        if (n <= n2) {
            return n2;
        }
        return Math.min(n, rru.aag(rqy2, 2));
    }

    private static int aag(rqy rqy2, int n) {
        if (rru.aah(rqy2, 25 + n)) {
            return 3;
        }
        if (rru.aah(rqy2, 50 + n)) {
            return 2;
        }
        return 1;
    }

    private static boolean aah(rqy rqy2, int n) {
        return 100L * (long)rqy2.xoz() <= (long)n * (long)rqy2.xpa();
    }

    public static int fkl(int n) {
        return n >= 1 && n <= 3 ? 2 + n - 1 : -1;
    }

    public static boolean apr(int n, int n2) {
        return n >= 1 && n2 > n;
    }

    public static int aad(rqy rqy2, rqy rqy3) {
        if (rqy2 == null || rqy3 == null) {
            return 0;
        }
        int n = 0;
        if (rru.aae(rqy2, rqy3)) {
            n |= 1;
        }
        if (rru.aaf(rqy2, rqy3)) {
            n |= 2;
        }
        if (rru.aag(rqy2, rqy3)) {
            n |= 4;
        }
        for (int i = 0; i < 3; ++i) {
            if (!rru.aaa(rqy2, rqy3, i)) continue;
            n |= 8 << i;
        }
        return n;
    }

    public static boolean aps(int n, int n2) {
        return n2 >= 0 && n2 < 3 && (n & 8 << n2) != 0;
    }

    public static boolean aae(rqy rqy2, rqy rqy3) {
        return rqy2 != null && rqy3 != null && !rru.aad(rqy2) && rqy3.ele() == 2;
    }

    public static boolean aaa(rqy rqy2, rqy rqy3, int n) {
        if (rqy2 == null || rqy3 == null || !rqy2.xms() || !rqy3.xms()) {
            return false;
        }
        int n2 = rqy3.fjl(n);
        return n2 != 0 && n2 != rqy2.fjl(n);
    }

    public static boolean aaf(rqy rqy2, rqy rqy3) {
        return rpx.aab(rqy2, rqy3);
    }

    public static boolean aag(rqy rqy2, rqy rqy3) {
        return rqy2 != null && rqy3 != null && rru.aad(rqy2) && !rru.aad(rqy3) && rqy3.xnq() == 2;
    }
}

