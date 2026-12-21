// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFSize;

public class kbb {
    public final lbb axhp;
    public final int axhq;
    public final SFSize axhr;
    public final SFSize axhs;
    public final nkh cwfl;
    public final int cwfm;
    static final /* synthetic */ boolean axht;

    public kbb(lbb lbb2, int n, SFSize sFSize, SFSize sFSize2) {
        this(lbb2, n, sFSize, sFSize2, null, 0);
    }

    public kbb(lbb lbb2, int n, SFSize sFSize, SFSize sFSize2, nkh nkh2, int n2) {
        if (!axht && lbb2 == null) {
            throw new AssertionError();
        }
        this.axhp = lbb2;
        this.axhq = n;
        this.axhr = sFSize;
        this.axhs = sFSize2;
        this.cwfl = nkh2;
        this.cwfm = n2;
    }

    static {
        axht = !kba.class.desiredAssertionStatus();
    }
}

