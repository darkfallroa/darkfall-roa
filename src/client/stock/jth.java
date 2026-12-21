// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jth
extends hpd {
    private jms apug = null;

    public jth(SFGuiDarkfall sFGuiDarkfall, jms jms2) {
        super(sFGuiDarkfall, null, "CONQUESTDETACHABLES", 816, new lml(lll.bdbj, "Gui_Window_Conquest_Detachable_Toggle", null, new nmc("Description")));
        this.apug = jms2;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        hpi hpi2 = new hpi(this);
        idy idy2 = new idy(this.amlx, this.apug, true);
        SFSize sFSize = new SFSize(idy2.ovl());
        sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.pah();
        SFSize sFSize2 = this.amlx.ozp().ovl();
        SFPoint sFPoint2 = new SFPoint(sFPoint.X + 40, sFPoint.Y - 10);
        if (sFPoint2.X + sFSize.W > sFSize2.W) {
            sFPoint2 = new SFPoint(sFPoint2.X - 32 - this.amlx.annr.anam.W - this.amlx.annr.anap.W, sFPoint2.Y);
        }
        hus hus2 = new hus(this.amlx, null, sFPoint2, sFSize, hvf2, new hvc(new nmc("")), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        hus2.aaz(idy2);
        return hus2;
    }
}

