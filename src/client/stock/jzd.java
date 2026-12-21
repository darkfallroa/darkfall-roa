// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jzd
extends koo {
    private boolean Initialized;

    public jzd(jzh jzh2, String string, boolean bl) {
        super((kbr)jzh2, string, jzh2.axln.ovl(), bl);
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
    }
}

