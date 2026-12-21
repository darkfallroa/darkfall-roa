// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hju
extends lfl
implements jzw {
    private boolean Initialized;

    public hju(SFGuiDarkfall sFGuiDarkfall, String string, kag kag2, lfo lfo2, boolean bl, boolean bl2) {
        super((kbr)sFGuiDarkfall, string, kag2, lfo2, bl, bl2);
    }

    @Override
    public void lyn() {
        assert (this.Initialized);
        assert (this.lyt().anuw.otu());
        if (this.ptl()) {
            this.ptq();
        }
    }

    @Override
    public void lyo() {
    }

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        assert (nfe.bpc(bl));
        if (!(kay2 instanceof ixp)) {
            return false;
        }
        ixp ixp2 = (ixp)kay2;
        return ixp2.aaa(this, bl);
    }

    @Override
    public void lyp() {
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
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        this.lyt().anuw.aaa(this, this.axfv.ozi());
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

