// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ryr
implements kag {
    final /* synthetic */ ihb cthz;

    ryr(ihb ihb2) {
        this.cthz = ihb2;
    }

    @Override
    public String mth() {
        return new nmc("cosmetic_spell_skins").fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new rcz(this.cthz.aqfv, sFPoint, sFSize);
    }
}

