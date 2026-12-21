// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;

public class ivf
extends kup {
    private boolean Initialized;

    public ivf(kbr kbr2, String string, SFPoint sFPoint, kuy kuy2, String string2, String string3, kuw[] kuwArray, String string4, boolean bl, Object object, kuw kuw2, kuw kuw3, ndk ndk2, int n) {
        super(kbr2, string, sFPoint, kuy2, string2, string3, kuwArray, string4, bl, object, kuw2, kuw3, ndk2, n);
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
        assert (this.Initialized);
        this.nnn().mpg();
    }

    protected final SFGuiDarkfall nnm() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final hus nnn() {
        return (hus)this.ovj();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

