// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public final class rmq {
    public static final int coez = 0;
    public static final int cofa = 1;
    public static final int cofb = 2;
    public static final float cofc = 3.0f;
    public static final float cofd = 1.0f;
    public static final float cofe = 20.0f;
    public final int coff;
    public final float cofg;
    public final float cofh;
    public final float cofi;
    public final float cofj;

    private rmq(int n, float f, float f2, float f3, float f4) {
        this.coff = n;
        this.cofg = f;
        this.cofh = f2;
        this.cofi = f3;
        this.cofj = f4;
    }

    public static rmq aaa(int n, boolean bl, float f, float f2, float f3, float f4) {
        boolean bl2 = n == 1 || n == 4;
        int n2 = bl2 && bl && f > 0.0f ? 1 : 0;
        float f5 = f4 > 0.0f ? f4 : 3.0f;
        f5 = Math.max(1.0f, Math.min(20.0f, f5));
        return new rmq(n2, f, f2, f3, f5);
    }

    public static rmq aaa(cks cks2, String string) {
        Object var3_3;
        if (cks2 == null) {
            return rmq.aaa(-1, false, 0.0f, 0.0f, 0.0f, 0.0f);
        }
        String string2 = string != null ? string : cks2.gga();
        Object v0 = var3_3 = string2 == null ? null : SFGamelogicInfo.sci().get(string2);
        if (!(var3_3 instanceof cku)) {
            return rmq.aaa(-1, false, 0.0f, 0.0f, 0.0f, cks2.gfy());
        }
        cku cku2 = var3_3;
        return rmq.aaa(cks2.ggu(), cku2.ghi(), cku2.ghm(), cku2.ghk(), cku2.ghl(), cks2.gfy());
    }

    public rmq xcm() {
        return new rmq(this.coff == 0 ? 0 : 2, this.cofg, this.cofh, this.cofi, this.cofj);
    }

    public float xcn() {
        return rmk.bfp(this.cofh);
    }
}

