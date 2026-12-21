// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jbd
extends kay {
    private boolean Initialized;
    private final kvo atdp;

    public jbd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(kbr2, string, sFPoint, sFSize);
        this.atdp = new kvo(kbr2, null, SFPoint.ZERO, this.lyt().annr.aneq.btxx, this.lyt().annr.aneq);
        this.atdp.abw(this.lyt().annr.aner);
        this.aal(this.atdp);
        this.mrg();
    }

    private void mrg() {
        SFPoint sFPoint = this.lyt().annr.anes;
        SFSize sFSize = this.lyt().annr.anet;
        this.ahl(sFPoint.X + sFSize.W, sFPoint.Y + sFSize.H);
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

