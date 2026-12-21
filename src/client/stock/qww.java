// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public final class qww {
    public static final float cjrp = 999.0f;

    private qww() {
    }

    public static float acq(cdi cdi2) {
        if (cdi2 == null) {
            return 1.0f;
        }
        if (!cdi2.acw(1232) || !cdi2.acw(1234)) {
            return 1.0f;
        }
        return qww.aaf(cdi2.getResourceType(), cdi2.adf(1232), cdi2.adf(1234));
    }

    public static float aaf(int n, float f, float f2) {
        float f3;
        qwv qwv2 = SFGamelogicInfo.vva();
        if (!qwv2.vui()) {
            return 1.0f;
        }
        if (f2 <= 0.0f || f2 == 999.0f) {
            return 1.0f;
        }
        float f4 = f / f2;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        float f5 = 1.0f - f4;
        float f6 = qwv2.eph(n);
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f5 <= f6) {
            return 1.0f;
        }
        float f7 = qwv2.epg(n);
        if (f7 <= 0.0f) {
            return 1.0f;
        }
        if (f7 > 1.0f) {
            f7 = 1.0f;
        }
        if ((f3 = 1.0f - f7 * (f5 - f6) / (1.0f - f6)) < 1.0f - f7) {
            f3 = 1.0f - f7;
        }
        return f3;
    }
}

