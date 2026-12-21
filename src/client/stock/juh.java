// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class juh
extends ixp {
    juh(juf juf2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwo kwo2, boolean bl, boolean bl2) {
        super(kbr2, string, sFPoint, sFSize, kwo2, bl, bl2);
    }

    @Override
    protected lfl aaa(kag kag2, String string) {
        return new jui(this, (SFGuiDarkfall)this.axfv, string, kag2, this.baon.baoz, this.baoq, this.baor);
    }
}

