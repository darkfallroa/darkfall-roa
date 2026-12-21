// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kkb
implements kag {
    final /* synthetic */ kjr ayuv;

    kkb(kjr kjr2) {
        this.ayuv = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brzh.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new kph(this.ayuv.anzq, "runeGlyphTab", sFSize);
    }
}

