// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class key
extends lay {
    private final kvo axvp;
    private boolean Initialized;

    public key(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kez kez2) {
        super(kbr2, string, sFPoint, sFSize);
        assert (kez2 != null);
        this.axvp = new kvo(this.axfv, null, SFPoint.ZERO, sFSize, kez2.axvr);
        this.axvp.abw(kez2.axvs);
        this.aal(this.axvp);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        this.axvp.aak(this.ovl());
    }
}

