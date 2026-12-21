// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class klf
implements kag {
    final /* synthetic */ SFGuiDarkfall ayzu;

    klf(kle kle2, SFGuiDarkfall sFGuiDarkfall) {
        this.ayzu = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return "Effects";
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new lbf(this.ayzu, "Character Effects", SFPoint.ZERO, new SFSize(640, 480));
    }
}

