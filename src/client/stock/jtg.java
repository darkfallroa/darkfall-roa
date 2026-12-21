// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jtg
extends hpd {
    public jtg(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CONQUEST", 286, lll.bdco);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        SFSize sFSize = this.amlx.annr.anam;
        sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        sFSize = sFSize.ajy(this.amlx.annr.awrv.btyc.W, 0);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfh, sFSize);
        if (sFPoint.X <= 0 && sFPoint.Y <= 0) {
            sFPoint = new SFPoint(this.amlx.ozp().ovl().W / 2 - sFSize.W / 2, this.amlx.ozp().ovl().H / 2 - sFSize.H / 2);
        }
        SFSize sFSize2 = this.amlx.annr.anao;
        sFSize2 = sFSize2.aau(hvf2.aorp.axdw.axud.piq());
        sFSize2 = sFSize2.ajy(this.amlx.annr.awrv.btyc.W, 0);
        SFSize sFSize3 = this.amlx.annr.anan;
        sFSize3 = sFSize3.aau(hvf2.aorp.axdw.axud.piq());
        sFSize3 = sFSize3.ajy(this.amlx.annr.awrv.btyc.W, 0);
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new hvc(nfb.bqtx), new ked(sFSize3, sFSize2), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        iek iek2 = new iek(this.amlx);
        SFComponentViewport sFComponentViewport = new SFComponentViewport(this.amlx, null, SFPoint.ZERO, this.amlx.annr.anam, this.amlx.awzx, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Always);
        hus2.aaz(sFComponentViewport);
        sFComponentViewport.ouf().aaa(iek2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.CONQUEST.triggerEvent();
    }
}

