// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class abe
extends ke {
    public int ResourceType;
    final /* synthetic */ guw abP;

    public abe(guw guw2, hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton.Mode mode, gbq gbq2, lzk lzk2) {
        this.abP = guw2;
        super(hnf2, string, sFPoint, sFSize, mode, gbq2, lzk2);
    }

    @Override
    public void cK() {
        if (guw.a(this.abP) == null || guw.a(this.abP).isEmpty()) {
            return;
        }
        for (clk clk2 : guw.a(this.abP)) {
            if (clk2.hWb.Type != this.ResourceType) continue;
            guw.a(this.abP, (lqj)clk2);
            break;
        }
        super.cK();
    }
}

