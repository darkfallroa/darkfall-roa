// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class icf {
    public final kbp apog;
    public final SFColorRGBA apoh;
    static final /* synthetic */ boolean apoi;

    public icf(kbp kbp2, SFColorRGBA sFColorRGBA) {
        this.apog = kbp2;
        this.apoh = sFColorRGBA;
    }

    public final boolean aaa(icf icf2) {
        return this.apog.aac(icf2.apog) && this.apoh.equals(icf2.apoh);
    }

    public boolean equals(Object object) {
        if (object instanceof icf) {
            return this.aaa((icf)object);
        }
        if (!apoi) {
            throw new AssertionError();
        }
        return false;
    }

    public String toString() {
        return "Font=" + String.valueOf(this.apog) + ", Color=" + String.valueOf(this.apoh);
    }

    static {
        apoi = !icc.class.desiredAssertionStatus();
    }
}

