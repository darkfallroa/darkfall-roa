// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jtt
extends hpd {
    private final ndk avwo = new jtu(this);
    final ndk cvys = new siq(this);

    public jtt(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "DESCRIPTION", 311, lll.bdcp);
        this.bat(true);
        this.ori();
    }

    @Override
    protected void lxh() {
        super.lxh();
        this.bat(false);
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = this.amlx.annr.anfn;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfo, sFSize);
        sir sir2 = new sir(this, this.amlx, null, sFPoint, sFSize, this.amlx.anox, new hvd(true), new kec(this.cvys), new ked(this.amlx.annr.anfp, this.amlx.annr.anfq));
        sir2.aaf(SFDocumentOptionsGui$HideBackgroundWindow.Description);
        SFComponentViewport sFComponentViewport = new SFComponentViewport(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.amlx.awzx);
        sir2.aaz(sFComponentViewport);
        ifj ifj2 = new ifj(this.amlx, null, SFPoint.ZERO, SFSize.btwg);
        sFComponentViewport.ouf().aaa(ifj2);
        if (sFComponentViewport.ouf() instanceof kkj) {
            sir2.xyg().abz(((kkj)sFComponentViewport.ouf()).yqa());
        }
        return sir2;
    }

    void ori() {
        boolean bl = this.amlx.anvb.mds().sse();
        this.bay(bl);
    }

    private void bat(boolean bl) {
        this.amlx.anvb.mds().sqw().aaa(bl, this.avwo);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jtt jtt2) {
        return jtt2.amlx;
    }
}

