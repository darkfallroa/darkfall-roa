// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kop
extends kom {
    private boolean Initialized;

    public kop(kbr kbr2, String string) {
        super(kbr2, string, kbr2.axln.ovl(), false);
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
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lyq() {
        axfu.brn("! CLICKIG IS NOW OWRKING HOLY SHIT");
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

