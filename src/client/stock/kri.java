// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class kri {
    public final krf aztq;
    public final int aztr;
    public final SFColorRGBA azts;
    public final SFColorRGBA aztt;
    public final SFColorRGBA aztu;
    public final SFColorRGBA aztv;
    public final nkh aztw;
    public final nkh aztx;
    static final /* synthetic */ boolean azty;

    public kri(krf krf2, int n, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, SFColorRGBA sFColorRGBA3, SFColorRGBA sFColorRGBA4, nkh nkh2, nkh nkh3) {
        if (!azty && krf2 == null) {
            throw new AssertionError();
        }
        if (!azty && n <= 0) {
            throw new AssertionError();
        }
        this.aztq = krf2;
        this.aztr = n;
        this.azts = sFColorRGBA;
        this.aztt = sFColorRGBA2;
        this.aztu = sFColorRGBA3;
        this.aztv = sFColorRGBA4;
        this.aztw = nkh2;
        this.aztx = nkh3;
    }

    static {
        azty = !krg.class.desiredAssertionStatus();
    }
}

