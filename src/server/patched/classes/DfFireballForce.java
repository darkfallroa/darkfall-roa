// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public final class DfFireballForce {
    static float adjust(String string, float f) {
        return string != null && string.toLowerCase(Locale.ROOT).matches("s_fireball(?:_area|_impact|_[0-9]+)?") ? f * 0.7f : f;
    }

    public static float adjust(float f, kor kor2) {
        return "roa64".equals(System.getProperty("dfhost.clientProfile")) && kor2 != null ? DfFireballForce.adjust(kor2.getSkillName(), f) : f;
    }

    private DfFireballForce() {
    }
}

