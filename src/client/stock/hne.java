// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hne
extends hnc {
    private boolean Initialized;

    public hne(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, hon hon2) {
        super(sFGuiDarkfall, string, sFPoint, n, hon2);
        int n2 = this.azmy.aznh.X;
        int n3 = this.azmy.aznh.Y;
        int n4 = this.ovt() - (n2 * 2 + 140 + this.azmy.azni.X);
        int n5 = n2;
        int n6 = this.ovu() - n3;
        npu npu2 = (npu)hon2.btz("AdvancedCoordinates");
        if (npu2 != null) {
            this.aal(new lfb((kbr)sFGuiDarkfall, null, new SFPoint(n5, n6 += 10), new SFSize(this.ovt() - 2 * n2, 26), sFGuiDarkfall.awys, npu2, hon2.aza("AdvancedCoordinates")));
            n6 += 26;
        }
        assert (nfe.dwt(n4));
        assert (nfe.dwt(n5));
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

    private void map() {
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

