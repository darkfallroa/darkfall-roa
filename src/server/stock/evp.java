// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public abstract class evp {
    public final dhe axJ;
    public final SFColorRGBA Color;
    static final /* synthetic */ boolean s;

    public evp(dhe dhe2, SFColorRGBA sFColorRGBA) {
        if (!s && dhe2 == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA == null) {
            throw new AssertionError();
        }
        this.axJ = dhe2;
        this.Color = sFColorRGBA;
    }

    public final boolean c(evp evp2) {
        return this.axJ.c(evp2.axJ) && this.Color.equals(evp2.Color);
    }

    public boolean equals(Object object) {
        if (object instanceof evp) {
            return this.c((evp)object);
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
        s = !dck.class.desiredAssertionStatus();
    }
}

