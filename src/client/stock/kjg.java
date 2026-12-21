// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjg
extends SFControlButton {
    final int ayrk;
    private SFGuiDarkfall anzq;
    private kvo ayrl;
    private SFComponentText alpr;
    private final int ayrm = 2;
    private final SFColorRGBA ayrn = jze.awkt;
    private final SFColorRGBA ayro = jze.awkv;
    private final SFColorRGBA ayrp = sjj.cwcw;
    private kvo ayrq;
    private final kwy ayrr = new kwz(new kbp("Arial", 9, 800, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);

    public kjg(kbr kbr2, SFPoint sFPoint, SFSize sFSize, int n) {
        super(kbr2, null, sFPoint, sFSize, SFControlButton$Mode.Click, ((SFGuiDarkfall)kbr2).awyr);
        this.anzq = (SFGuiDarkfall)kbr2;
        this.ayrk = n;
        this.pha();
        this.phb();
        this.phc();
        int n2 = 4;
        int n3 = this.ayrl.ovt() + n2;
        int n4 = 4;
        SFSize sFSize2 = sFSize.ajy(-n3 - n4, sFSize.H);
        SFPoint sFPoint2 = new SFPoint(n3, -sFSize2.H / 4);
        this.aak(sFPoint2, sFSize2);
    }

    private void pha() {
        kvo kvo2 = new kvo((kbr)this.anzq, null, SFPoint.ZERO, this.ovl(), this.anzq.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(this.ayrp);
    }

    private void phb() {
        kvo kvo2 = new kvo((kbr)this.anzq, null, new SFPoint(0, this.ovu() - 2), new SFSize(this.ovt(), 2), this.anzq.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(this.ayrn);
        this.ayrq = kvo2;
    }

    private void phc() {
        SFSize sFSize = new SFSize(this.ovu() - 2, this.ovu() - 2);
        SFPoint sFPoint = SFPoint.ZERO;
        this.ayrl = kjc.pgr().aaa(this.ayrk, this.axfv, sFPoint, sFSize);
        this.aal(this.ayrl);
    }

    private void aak(SFPoint sFPoint, SFSize sFSize) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ayrk);
        String string = njb2.getNameUtterance().fjh();
        this.alpr = new SFComponentText(this.axfv, null, sFPoint, sFSize, this.ayrr, string);
        this.aal(this.alpr);
    }

    public void dfo(int n) {
        boolean bl = this.ayrk == n;
        this.bga(bl);
        this.ayrq.abw(bl ? this.ayro : this.ayrn);
    }
}

