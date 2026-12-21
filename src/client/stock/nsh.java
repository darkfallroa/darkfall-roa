// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class nsh {
    private nsh() {
    }

    public static SFVector3 aab(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f) {
        f = nhd.aax(f, 0.0f, 1.0f);
        float f2 = 1.0f - f;
        f2 *= f2;
        float f3 = 2.0f * f * (1.0f - f);
        float f4 = f * f;
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.multiply(f2);
        SFVector3 sFVector35 = new SFVector3(sFVector34);
        sFVector34.set(sFVector32);
        sFVector34.multiply(f3);
        sFVector35.add(sFVector34);
        sFVector34.set(sFVector33);
        sFVector34.multiply(f4);
        sFVector35.add(sFVector34);
        return sFVector35;
    }

    public static SFVector3 aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, SFVector3 sFVector34, float f) {
        float f2 = 1.0f - f;
        float f3 = f2 * f2 * f2;
        float f4 = f2 * f2 * f * 3.0f;
        float f5 = f2 * f * f * 3.0f;
        float f6 = f * f * f;
        return new SFVector3(f3 * sFVector3.x + f4 * sFVector32.x + f5 * sFVector33.x + f6 * sFVector34.x, f3 * sFVector3.y + f4 * sFVector32.y + f5 * sFVector33.y + f6 * sFVector34.y, f3 * sFVector3.z + f4 * sFVector32.z + f5 * sFVector33.z + f6 * sFVector34.z);
    }

    public static float aah(float f, float f2, float f3, float f4) {
        f4 = nhd.aax(f4, 0.0f, 1.0f);
        float f5 = 1.0f - f4;
        f5 *= f5;
        float f6 = 2.0f * f4 * (1.0f - f4);
        float f7 = f4 * f4;
        return f * f5 + f6 * f2 + f7 * f3;
    }

    public static SFColorRGBA aaa(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, SFColorRGBA sFColorRGBA3, float f) {
        f = nhd.aax(f, 0.0f, 1.0f);
        float f2 = 1.0f - f;
        f2 *= f2;
        float f3 = 2.0f * f * (1.0f - f);
        float f4 = f * f;
        float f5 = f2 * sFColorRGBA.r + f3 * sFColorRGBA2.r + f4 * sFColorRGBA3.r;
        float f6 = f2 * sFColorRGBA.g + f3 * sFColorRGBA2.g + f4 * sFColorRGBA3.g;
        float f7 = f2 * sFColorRGBA.b + f3 * sFColorRGBA2.b + f4 * sFColorRGBA3.b;
        float f8 = f2 * sFColorRGBA.a + f3 * sFColorRGBA2.a + f4 * sFColorRGBA3.a;
        SFColorRGBA sFColorRGBA4 = new SFColorRGBA(f5, f6, f7, f8, true);
        return sFColorRGBA4;
    }

    public static nir aaa(nir nir2, nir nir3, nir nir4, float f) {
        f = nhd.aax(f, 0.0f, 1.0f);
        float f2 = 1.0f - f;
        f2 *= f2;
        float f3 = 2.0f * f * (1.0f - f);
        float f4 = f * f;
        nir nir5 = nir.aab(nir2, nir3, f2);
        nir nir6 = nir.aab(nir5, nir4, f4);
        return nir6;
    }
}

