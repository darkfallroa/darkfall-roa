// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hxt
extends hus {
    private boolean Initialized;
    private hxu apas;

    public hxt(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, boolean bl, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, new hvd(true), new ked(sFGuiDarkfall.annr.clfo, sFGuiDarkfall.annr.amym), new jzq(true), new huz(ndk2), new hva(bl));
        this.aaf(SFDocumentOptionsGui$HideBackgroundWindow.MountStatusBar);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        super.lzw();
        ((jaz)this.pcu()).nrs();
    }

    public final void mre() {
        if (this.apas == null) {
            this.apas = new hxu(this, this.mrf());
        }
        this.apas.mfn();
    }

    final SFGuiDarkfall mrf() {
        return (SFGuiDarkfall)this.axfv;
    }

    hop mrd() {
        return this.mrf().anvb.mcz();
    }

    @Override
    public void lzj() {
        super.lzj();
        if (this.xyg() == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        this.xyg().aan(arrayList, arrayList2);
        if (arrayList.size() > 0 && arrayList2.size() == arrayList.size()) {
            this.mrf().aaa(arrayList.toArray(new String[0]), arrayList2.toArray(new ndk[0]));
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

