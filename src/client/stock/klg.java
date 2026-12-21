// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class klg
implements kag {
    final /* synthetic */ SFGuiDarkfall ayzv;

    klg(kle kle2, SFGuiDarkfall sFGuiDarkfall) {
        this.ayzv = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return "Titles";
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        klh klh2 = new klh(this.ayzv, "Character Titles", SFPoint.ZERO);
        return klh2;
    }
}

