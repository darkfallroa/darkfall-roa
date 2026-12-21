// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;

public class hnd
extends hnc {
    private final lfb alzj;
    private boolean Initialized;

    public hnd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, hol hol2) {
        super(sFGuiDarkfall, string, sFPoint, n, hol2);
        int n2 = this.azmy.aznh.X;
        int n3 = this.azmy.aznh.Y;
        int n4 = this.ovt() - (n2 * 2 + 140 + this.azmy.azni.X);
        int n5 = n2;
        int n6 = this.ovu() - n3 + 26 + 10;
        lfa lfa2 = this.lyt().awys;
        this.alzj = null;
        this.ahm(n, n6 + n3);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.map();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        super.lzv();
        this.map();
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void map() {
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

