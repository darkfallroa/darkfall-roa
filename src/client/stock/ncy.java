// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class ncy {
    public float boob;
    public float ifl;
    public float booc;
    public float bood;

    public void aaa(ncy ncy2, float f) {
        this.boob += (ncy2.boob - this.boob) * f;
        this.ifl += (ncy2.ifl - this.ifl) * f;
        this.booc += (ncy2.booc - this.booc) * f;
        this.bood += (ncy2.bood - this.bood) * f;
    }

    public void aaa(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, float f) {
        this.boob = sFColorRGBA.r + (sFColorRGBA2.r - sFColorRGBA.r) * f;
        this.ifl = sFColorRGBA.g + (sFColorRGBA2.g - sFColorRGBA.g) * f;
        this.booc = sFColorRGBA.b + (sFColorRGBA2.b - sFColorRGBA.b) * f;
        this.bood = sFColorRGBA.a + (sFColorRGBA2.a - sFColorRGBA.a) * f;
    }

    public void aco(SFColorRGBA sFColorRGBA) {
        this.boob = sFColorRGBA.r;
        this.ifl = sFColorRGBA.g;
        this.booc = sFColorRGBA.b;
        this.bood = sFColorRGBA.a;
    }
}

