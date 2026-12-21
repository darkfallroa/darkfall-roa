// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public final class sfh {
    public static final SFColorRGBA cveq = new SFColorRGBA(1.0f, 0.82f, 0.3f);
    private static final float cver = 0.25f;
    private static final float cves = 0.99f;
    private static final double cvet = 1.1;

    public static float aaa(nde nde2) {
        double d = (1.0 + Math.cos(nde2.ryj() / 1.1 * 2.0 * Math.PI)) / 2.0;
        return (float)(0.25 + d * (double)0.74f);
    }

    public static SFColorRGBA aab(nde nde2) {
        return new SFColorRGBA(1.0f, 1.0f, 1.0f, sfh.aaa(nde2));
    }

    public static SFColorRGBA aac(nde nde2) {
        return new SFColorRGBA(sfh.cveq.r, sfh.cveq.g, sfh.cveq.b, sfh.aaa(nde2));
    }

    public static float aad(nde nde2) {
        return (sfh.aaa(nde2) - 0.25f) / 0.74f;
    }

    public static SFColorRGBA aaa(SFColorRGBA sFColorRGBA, nde nde2) {
        float f = sfh.aad(nde2);
        return new SFColorRGBA(sFColorRGBA.r + (sfh.cveq.r - sFColorRGBA.r) * f, sFColorRGBA.g + (sfh.cveq.g - sFColorRGBA.g) * f, sFColorRGBA.b + (sfh.cveq.b - sFColorRGBA.b) * f, sFColorRGBA.a);
    }

    public static kwy aah(kwy kwy2) {
        if (kwy2 == null) {
            return null;
        }
        if (kwy2 instanceof kxa) {
            kxa kxa2 = (kxa)kwy2;
            return new kxa(kxa2.bapz, cveq, kxa2.baqd, kxa2.baqe);
        }
        return new kxa(kwy2.bapz, cveq, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    private sfh() {
    }
}

