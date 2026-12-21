// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public class noz {
    public static final List bven;
    public final nov bveo;
    public final String bvep;
    static final /* synthetic */ boolean bveq;

    public noz(nov nov2, String string) {
        if (!bveq && nov2 == null) {
            throw new AssertionError();
        }
        if (!bveq && string == null) {
            throw new AssertionError();
        }
        if (!bveq && !nle.btf(string)) {
            throw new AssertionError((Object)("Name: " + string + " INVALID"));
        }
        this.bveo = nov2;
        this.bvep = string;
    }

    public String toString() {
        return super.toString() + ":" + this.bvep + ":" + this.bveo.toString();
    }

    static {
        bveq = !nox.class.desiredAssertionStatus();
        bven = Collections.emptyList();
    }
}

