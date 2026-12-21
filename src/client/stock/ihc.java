// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ihc
implements kag {
    final /* synthetic */ ihb aqgb;

    ihc(ihb ihb2) {
        this.aqgb = ihb2;
    }

    @Override
    public String mth() {
        return new nmc("cosmetic_mount_skins").fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new sbz(this.aqgb.aqfv, sFPoint, sFSize);
    }
}

