// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class seh
extends jbe {
    final /* synthetic */ SFGuiDarkfall cuzp;

    seh(sed sed2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, int n2, SFSize sFSize, nkh nkh2, boolean bl, SFGuiDarkfall sFGuiDarkfall2) {
        this.cuzp = sFGuiDarkfall2;
        super(sFGuiDarkfall, string, sFPoint, n, n2, sFSize, nkh2, bl);
    }

    @Override
    protected boolean yju() {
        return !this.cuzp.crhv.mfc();
    }
}

