// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class hoo {
    private hoo() {
    }

    public static SFVector3 b(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f2) {
        f2 = izc.r(f2, 0.0f, 1.0f);
        float f3 = 1.0f - f2;
        f3 *= f3;
        float f4 = 2.0f * f2 * (1.0f - f2);
        float f5 = f2 * f2;
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.multiply(f3);
        SFVector3 sFVector35 = new SFVector3(sFVector34);
        sFVector34.set(sFVector32);
        sFVector34.multiply(f4);
        sFVector35.add(sFVector34);
        sFVector34.set(sFVector33);
        sFVector34.multiply(f5);
        sFVector35.add(sFVector34);
        return sFVector35;
    }

    public static float c(float f2, float f3, float f4, float f5) {
        f5 = izc.r(f5, 0.0f, 1.0f);
        float f6 = 1.0f - f5;
        f6 *= f6;
        float f7 = 2.0f * f5 * (1.0f - f5);
        float f8 = f5 * f5;
        return f2 * f6 + f7 * f3 + f8 * f4;
    }

    public static SFColorRGBA a(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, SFColorRGBA sFColorRGBA3, float f2) {
        f2 = izc.r(f2, 0.0f, 1.0f);
        float f3 = 1.0f - f2;
        f3 *= f3;
        float f4 = 2.0f * f2 * (1.0f - f2);
        float f5 = f2 * f2;
        float f6 = f3 * sFColorRGBA.r + f4 * sFColorRGBA2.r + f5 * sFColorRGBA3.r;
        float f7 = f3 * sFColorRGBA.g + f4 * sFColorRGBA2.g + f5 * sFColorRGBA3.g;
        float f8 = f3 * sFColorRGBA.b + f4 * sFColorRGBA2.b + f5 * sFColorRGBA3.b;
        float f9 = f3 * sFColorRGBA.a + f4 * sFColorRGBA2.a + f5 * sFColorRGBA3.a;
        SFColorRGBA sFColorRGBA4 = new SFColorRGBA(f6, f7, f8, f9, true);
        return sFColorRGBA4;
    }

    public static jei a(jei jei2, jei jei3, jei jei4, float f2) {
        f2 = izc.r(f2, 0.0f, 1.0f);
        float f3 = 1.0f - f2;
        f3 *= f3;
        float f4 = 2.0f * f2 * (1.0f - f2);
        float f5 = f2 * f2;
        jei jei5 = jei.b(jei2, jei3, f3);
        jei jei6 = jei.b(jei5, jei4, f5);
        return jei6;
    }
}

