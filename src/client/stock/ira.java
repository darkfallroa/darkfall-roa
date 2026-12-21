// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ira {
    public final nlg aroh;
    public final ndk aroi;
    public final nki aroj;
    public final lmi arok;
    public irb arol = null;
    SFPoint arom;
    SFSize aron;
    public List abnr = null;
    static final /* synthetic */ boolean aroo;

    public ira(nlg nlg2, ndk ndk2, nki nki2, lmi lmi2) {
        if (!aroo && nlg2 == null) {
            throw new AssertionError();
        }
        if (!aroo && ndk2 == null) {
            throw new AssertionError();
        }
        this.aroh = nlg2;
        this.aroi = ndk2;
        this.aroj = nki2;
        this.arok = lmi2;
    }

    public boolean isGroup() {
        return this.abnr != null && !this.abnr.isEmpty();
    }

    static {
        aroo = !iqt.class.desiredAssertionStatus();
    }
}

