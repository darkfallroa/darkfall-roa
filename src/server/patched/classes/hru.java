// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.message.SFMessageBase;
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
    private static ArrayList buj = kvs.Il((int)5);
    private static ArrayList buk = kvs.Il((int)5);
    private static ArrayList bul = kvs.Il((int)5);
    private static ArrayList bum = kvs.Il((int)5);
    private static ArrayList bun = kvs.Il((int)5);
    private final drx aZn;
    private static final boolean bX = false;

    public hru(drx drx2) {
        this.aZn = drx2;
        hru.initialize();
    }

    public static void initialize() {
        int n;
        if (Initialized) {
            return;
        }
        for (n = 1; n < 6; ++n) {
            buj.add(lut.Q((String)("se_pe_watersplash" + n)));
            buk.add(lut.Q((String)("se_pe_watersplash" + n)));
            bul.add(lut.Q((String)("se_pe_watersplash" + n)));
            bum.add(lut.Q((String)("se_pe_watersplash" + n)));
        }
        for (n = 1; n < 6; ++n) {
            bun.add(lut.Q((String)(buf + n)));
        }
        Initialized = true;
    }

    public final void a(float f, float f2, int n) {
        if (n == lft.lfk) {
            this.f(f, f2);
        } else if (n == lft.lfm) {
            this.g(f, f2);
        } else if (n == lft.lfn) {
            this.h(f, f2);
        } else if (n == lft.lfo) {
            this.e(f, f2);
        } else {
            this.e(f, f2);
        }
    }

    public final void a(float f, float f2, int[] nArray) {
        int n = (Integer)bun.get(this.i(f, f2));
        if (n < 0) {
            return;
        }
        this.gK(n);
    }

    public final float a(float f, float f2, int[] nArray, float f3, float f4) {
        if (f3 <= 5.0f) {
            return 0.0f;
        }
        int n = this.i(f, f2);
        if (n < 3) {
            return 0.0f;
        }
        float f5 = 0.0f;
        f5 = n < 4 ? f4 * 0.1f : f4 * 0.4f;
        if (this.aZn.bbg()) {
            f5 = lgv.a((beo)((Object)this.aZn), f5);
        }
        if (f3 - f5 <= 5.0f) {
            f5 = f3 - 5.0f;
        }
        return f5;
    }

    private void e(float f, float f2) {
        int n = (Integer)buj.get(this.i(f, f2));
        if (n < 0) {
            return;
        }
        this.gK(n);
    }

    private void f(float f, float f2) {
        int n = (Integer)buk.get(this.i(f, f2));
        if (n < 0) {
            return;
        }
        this.gK(n);
    }

    private void g(float f, float f2) {
        int n = (Integer)bum.get(this.i(f, f2));
        if (n < 0) {
            return;
        }
        this.gK(n);
    }

    private void h(float f, float f2) {
        int n = (Integer)bul.get(this.i(f, f2));
        if (n < 0) {
            return;
        }
        this.gK(n);
    }

    private int i(float f, float f2) {
        return DfLandingImpact.band(f, f2);
    }

    private void gK(int n) {
        if (this.aZn.bu() == null) {
            return;
        }
        assert (n > 0);
        SFGUID sFGUID = bvd.cZb;
        SFGUID sFGUID2 = null;
        if (this.aZn.isServerObject()) {
            sFGUID = bvd.cZc;
            sFGUID2 = this.aZn.yg().kP();
        }
        gmp gmp2 = (gmp)this.aZn.getMessageDelegator().a(13057, this.aZn.getGUID(), sFGUID);
        gmp2.SpecialEffectType = n;
        gmp2.TargetObjectGUID = this.aZn.bu().getGUID();
        gmp2.TargetPosition = this.aZn.bu().getPosition();
        gmp2.IgnoreSubscriberGUID = sFGUID2;
        this.aZn.getMessageDelegator().w((SFMessageBase)gmp2);
    }
}

