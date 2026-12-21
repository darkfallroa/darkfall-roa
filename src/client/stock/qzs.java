// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class qzs {
    public static final float copm = 0.25f;

    private qzs() {
    }

    public static float aaa(float f, boolean bl, int n) {
        int n2 = SFSkillConstants.aad(f, bl);
        if (n < n2) {
            return 0.0f;
        }
        return (float)n / (float)n2;
    }

    public static float aoq(int n, int n2) {
        if (n <= 0 || n2 <= 0) {
            return 1.0f;
        }
        float f = (float)n / (float)n2;
        if (f >= 1.0f) {
            return 1.0f;
        }
        return Math.max(0.25f, f);
    }

    public static float bfu(float f) {
        if (f <= 0.0f || f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static int equ(int n) {
        int n2 = n < 1 ? 1 : n;
        return 50 << n2 - 1;
    }

    public static float aab(float f, boolean bl, int n) {
        float f2 = qzs.aaa(f, bl, n);
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        int n2 = SFSkillConstants.aad(f, bl);
        return 25.0f / (float)qzs.equ(n2) * f2;
    }

    public static float aac(float f, boolean bl, int n) {
        return qzs.aab(f, bl, n) / 5.0f;
    }
}

