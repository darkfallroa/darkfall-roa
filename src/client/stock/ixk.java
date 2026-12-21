// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ixk
extends kwh {
    private boolean Initialized;

    public void czy(int n) {
        this.banq.abp(n, false);
    }

    public ixk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ixl ixl2, boolean bl, boolean bl2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, ixl2, ixk.aaa(sFGuiDarkfall, ixl2.asom, bl, bl2));
    }

    public ixk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ixl ixl2, kwm kwm2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, ixl2, kwm2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private static kwm aaa(SFGuiDarkfall sFGuiDarkfall, kwo kwo2, boolean bl, boolean bl2) {
        ixp ixp2 = new ixp(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(0, kwo2.baox), kwo2, bl, bl2);
        return ixp2;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

