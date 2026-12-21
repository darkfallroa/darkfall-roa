// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFGUID;

public class hru {
    private static final String bub = "se_pe_watersplash";
    private static final String buc = "se_pe_watersplash";
    private static final String bud = "se_pe_watersplash";
    private static final String bue = "se_pe_watersplash";
    private static final String buf = "se_pe_landimpact";
    private static boolean Initialized = false;
    private static final float bug = 5.0f;
    private static final float buh = 0.1f;
    private static final float bui = 0.4f;
    private static ArrayList buj = kvs.Il(5);
    private static ArrayList buk = kvs.Il(5);
    private static ArrayList bul = kvs.Il(5);
    private static ArrayList bum = kvs.Il(5);
    private static ArrayList bun = kvs.Il(5);
    private final drx aZn;
    private static final boolean bX = false;

    public hru(drx drx2) {
        this.aZn = drx2;
        hru.initialize();
    }

    public static void initialize() {
        int n2;
        if (Initialized) {
            return;
        }
        for (n2 = 1; n2 < 6; ++n2) {
            buj.add(lut.Q("se_pe_watersplash" + n2));
            buk.add(lut.Q("se_pe_watersplash" + n2));
            bul.add(lut.Q("se_pe_watersplash" + n2));
            bum.add(lut.Q("se_pe_watersplash" + n2));
        }
        for (n2 = 1; n2 < 6; ++n2) {
            bun.add(lut.Q(buf + n2));
        }
        Initialized = true;
    }

    public final void a(float f2, float f3, int n2) {
        if (n2 == lft.lfk) {
            this.f(f2, f3);
        } else if (n2 == lft.lfm) {
            this.g(f2, f3);
        } else if (n2 == lft.lfn) {
            this.h(f2, f3);
        } else if (n2 == lft.lfo) {
            this.e(f2, f3);
        } else {
            this.e(f2, f3);
        }
    }

    public final void a(float f2, float f3, int[] nArray) {
        int n2 = (Integer)bun.get(this.i(f2, f3));
        if (n2 < 0) {
            return;
        }
        this.gK(n2);
    }

    public final float a(float f2, float f3, int[] nArray, float f4, float f5) {
        if (f4 <= 5.0f) {
            return 0.0f;
        }
        int n2 = this.i(f2, f3);
        if (n2 < 3) {
            return 0.0f;
        }
        float f6 = 0.0f;
        f6 = n2 < 4 ? f5 * 0.1f : f5 * 0.4f;
        if (this.aZn.bbg()) {
            f6 = lgv.a((beo)this.aZn, f6);
        }
        if (f4 - f6 <= 5.0f) {
            f6 = f4 - 5.0f;
        }
        return f6;
    }

    private void e(float f2, float f3) {
        int n2 = (Integer)buj.get(this.i(f2, f3));
        if (n2 < 0) {
            return;
        }
        this.gK(n2);
    }

    private void f(float f2, float f3) {
        int n2 = (Integer)buk.get(this.i(f2, f3));
        if (n2 < 0) {
            return;
        }
        this.gK(n2);
    }

    private void g(float f2, float f3) {
        int n2 = (Integer)bum.get(this.i(f2, f3));
        if (n2 < 0) {
            return;
        }
        this.gK(n2);
    }

    private void h(float f2, float f3) {
        int n2 = (Integer)bul.get(this.i(f2, f3));
        if (n2 < 0) {
            return;
        }
        this.gK(n2);
    }

    private int i(float f2, float f3) {
        float f4 = Math.abs(f2);
        float f5 = Math.abs(f3);
        if (f2 < 1.0f) {
            return 0;
        }
        if (f5 < 3.0f) {
            return 0;
        }
        if (f5 < 8.0f) {
            return 1;
        }
        if (f5 < 13.0f) {
            return 2;
        }
        if (f5 < 20.0f) {
            return 3;
        }
        return 4;
    }

    private void gK(int n2) {
        if (this.aZn.bu() == null) {
            return;
        }
        assert (n2 > 0);
        SFGUID sFGUID = bvd.cZb;
        SFGUID sFGUID2 = null;
        if (this.aZn.isServerObject()) {
            sFGUID = bvd.cZc;
            sFGUID2 = this.aZn.yg().kP();
        }
        gmp gmp2 = (gmp)this.aZn.getMessageDelegator().a(13057, this.aZn.getGUID(), sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.TargetObjectGUID = this.aZn.bu().getGUID();
        gmp2.TargetPosition = this.aZn.bu().getPosition();
        gmp2.IgnoreSubscriberGUID = sFGUID2;
        this.aZn.getMessageDelegator().w(gmp2);
    }
}

