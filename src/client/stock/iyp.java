// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class iyp
extends SFComponentText {
    int aopg = 0;

    iyp(iyk iyk2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2, int n) {
        super(kbr2, string, sFPoint, sFSize, kwy2, string2);
        this.aopg = n;
    }

    @Override
    public boolean agi(int n, int n2) {
        return this.aopg > 0 && super.agi(n, n2);
    }
}

