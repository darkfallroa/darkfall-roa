// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kbv
extends hus {
    kbv(kbr kbr2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, kea ... keaArray) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, keaArray);
    }

    @Override
    protected float mpk() {
        return 1.0f;
    }

    @Override
    protected SFColorRGBA mph() {
        return SFColorRGBA.COLORSHIFT_NEUTRAL;
    }
}

