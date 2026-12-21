// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public final class kpa {
    public final koy azmv;
    public final lew azmw;
    public nkh cwxa;
    public SFColorRGBA cwxb;
    static final /* synthetic */ boolean azmx;

    public kpa(koy koy2, lew lew2, nkh nkh2, SFColorRGBA sFColorRGBA) {
        this(koy2, lew2);
        this.cwxa = nkh2;
        this.cwxb = sFColorRGBA;
    }

    public kpa(koy koy2, lew lew2) {
        if (!azmx && koy2 == null) {
            throw new AssertionError();
        }
        if (!azmx && lew2 == null) {
            throw new AssertionError();
        }
        this.azmv = koy2;
        this.azmw = lew2;
    }

    static {
        azmx = !koz.class.desiredAssertionStatus();
    }
}

