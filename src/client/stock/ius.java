// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ius
extends iuk {
    final iuu aseh;
    final nkm asei;
    private final ndk asej = new iut(this);
    private boolean Initialized;
    private boolean asek;

    public ius(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iuu iuu2, float f, float f2, float f3, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, iuu2.asen, f, f2, f3, nlg2);
        this.aseh = iuu2;
        this.asei = new nkm(sFGuiDarkfall.axkj);
    }

    public void bcz(boolean bl) {
        if (bl == this.asek) {
            return;
        }
        this.asek = bl;
        this.nnb();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bcy(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.asei.ski()) {
            this.asei.skk();
        }
        this.bcy(false);
        super.cne();
        this.Initialized = false;
    }

    protected void nnb() {
        this.asei.bpn(this.asek);
        this.atd(this.asek ? 0.0f : 1.0f);
    }

    void atd(float f) {
        assert (f >= 0.0f && f <= 1.0f);
        SFColorRGBA sFColorRGBA = this.asde.pof();
        this.asde.abw(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f));
    }

    private void bcy(boolean bl) {
        this.asei.skh().aaa(bl, this.asej);
    }
}

