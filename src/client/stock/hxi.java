// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hxi
extends lay
implements jzw {
    private final kvo aozs;
    private final lft aozt;
    private final lft aozu;
    private final lft aozv;
    private final ndk aozw;
    final nkh[] aozx;
    private final String aozy;
    private final boolean aozz;
    private final ndk apaa = new hxj(this);
    private final ndk apab = new hxk(this);
    private final ndk apac = new hxl(this);
    boolean Initialized;
    private boolean Finished;
    int edw;

    public hxi(SFGuiDarkfall sFGuiDarkfall, String string, String string2, nkh[] nkhArray, boolean bl, ndk ndk2) {
        super(sFGuiDarkfall, string, sFGuiDarkfall.axln.ovw().getPointToCenter(nkhArray[0].btxx), nkhArray[0].btxx);
        this.aozy = string2;
        this.aozx = nkhArray;
        this.aozz = bl;
        this.aozw = ndk2;
        SFSize sFSize = nkhArray[0].btxx;
        this.aozs = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, null, nkhArray[0]);
        this.aal(this.aozs);
        this.aozt = new lft(this.axfv, null, new SFPoint(sFSize.W - sFGuiDarkfall.annr.ankn.btyc.W - 20, 50), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.ankn);
        this.aozt.pti().aaa(true, this.apaa);
        this.aal(this.aozt);
        int n = sFSize.H - sFGuiDarkfall.annr.anki.btyc.H - 16;
        this.aozu = new lft(this.axfv, null, new SFPoint(16, n), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.ankl);
        this.aozu.pti().aaa(true, this.apab);
        this.aal(this.aozu);
        this.aozv = new lft(this.axfv, null, new SFPoint(sFSize.W - sFGuiDarkfall.annr.anki.btyc.W - 16, n), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anki);
        this.aozv.pti().aaa(true, this.apac);
        this.aal(this.aozv);
        this.edw = 0;
        this.imx();
    }

    public final boolean mqx() {
        return this.Finished;
    }

    public final boolean mqy() {
        return this.aozz;
    }

    public final String mqz() {
        return this.aozy;
    }

    @Override
    public void lyq() {
        this.mpg();
        super.lyq();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public final void lyn() {
    }

    @Override
    public final void lyo() {
    }

    @Override
    public final boolean aaa(kay kay2, boolean bl) {
        assert (nfe.ahn(kay2));
        if (!bl) {
            SFPoint sFPoint = this.lyt().anuw.otr();
            this.abk(sFPoint);
            koo koo2 = (koo)kay2;
            koo2.aab(this);
        }
        return true;
    }

    @Override
    public final void lyp() {
    }

    private void mpg() {
        this.lyt().anuw.aaa(this, this.axfv.ozi());
    }

    void cyp() {
        if (this.edw >= this.aozx.length - 1) {
            return;
        }
        ++this.edw;
        this.axfv.aaa(new njs("se_ui_advance_tutorial"));
        this.imx();
    }

    void mqt() {
        if (this.edw <= 0) {
            return;
        }
        --this.edw;
        this.imx();
    }

    void fdo() {
        this.Finished = true;
        this.aozw.observeEvent();
    }

    void close() {
        this.Finished = false;
        this.aozw.observeEvent();
    }

    private void imx() {
        this.aozs.aag(this.aozx[this.edw]);
        boolean bl = this.edw == this.aozx.length - 1;
        this.aozu.bga(this.edw == 0);
        this.aozv.aaa(bl ? this.lyt().annr.ankj : this.lyt().annr.anki);
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

