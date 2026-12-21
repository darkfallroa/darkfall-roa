// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class fgs {
    public final dhe axJ;
    public final SFColorRGBA Color;
    static final /* synthetic */ boolean s;

    public fgs(dhe dhe2, SFColorRGBA sFColorRGBA) {
        this.axJ = dhe2;
        this.Color = sFColorRGBA;
    }

    public final boolean a(fgs fgs2) {
        return this.axJ.c(fgs2.axJ) && this.Color.equals(fgs2.Color);
    }

    public boolean equals(Object object) {
        if (object instanceof fgs) {
            return this.a((fgs)object);
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    public String toString() {
        return "Font=" + this.axJ + ", Color=" + this.Color;
    }

    static {
        s = !afe.class.desiredAssertionStatus();
    }
}

