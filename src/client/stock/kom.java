// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kom
extends kay {
    public final boolean azkt;
    private final ndk azku = new kon(this);
    private boolean Initialized;

    public kom(kbr kbr2, String string, SFSize sFSize, boolean bl) {
        super(kbr2, string, SFPoint.ZERO, sFSize);
        this.azkt = bl;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
        kay kay2 = this.ovj();
        if (kay2 != null) {
            kay2.ouz().aaa(bl, this.azku);
        }
    }
}

