// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kle
extends ixk {
    public kle(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axco, false, false);
        super.aaa(new klf(this, sFGuiDarkfall));
        super.aaa(new klg(this, sFGuiDarkfall));
        if (this.banq.pqi() > 0) {
            this.banq.abp(0, false);
        }
    }
}

