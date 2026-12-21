// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hxm
extends hus {
    private boolean Initialized;
    private hxr apak;

    public hxm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, boolean bl, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, new hvd(true), new ked(sFGuiDarkfall.annr.amyl, sFGuiDarkfall.annr.amym), new jzq(true), new huz(ndk2), new hva(bl));
        this.aaf(SFDocumentOptionsGui$HideBackgroundWindow.StatusBar);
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
        ((jba)this.pcu()).nrs();
    }

    public final void mrb() {
        if (this.apak == null) {
            this.apak = new hxr(this, this.mrc());
        }
        this.apak.mfn();
    }

    final SFGuiDarkfall mrc() {
        return (SFGuiDarkfall)this.axfv;
    }

    hop mrd() {
        return this.mrc().anvb.mcy();
    }

    @Override
    public void lzj() {
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        SFComponent sFComponent = this.pcu();
        if (sFComponent != null && sFComponent instanceof jba) {
            if (!this.mrc().mfz().aogl.omu()) {
                arrayList.add("Create Party");
                arrayList2.add(new hxn(this));
            } else {
                arrayList.add("Leave Party");
                arrayList2.add(new hxo(this));
                this.mrc().aaa(new String[]{"Leave Party"}, new ndk[]{new hxp(this)});
            }
            if (!this.mrc().mfz().aohf.oiq()) {
                arrayList.add(nfb.bsxo.fjh());
                arrayList2.add(new hxq(this));
            }
        }
        if (this.xyg() != null) {
            this.xyg().aan(arrayList, arrayList2);
        }
        if (arrayList.size() > 0 && arrayList2.size() == arrayList.size()) {
            this.mrc().aaa(arrayList.toArray(new String[0]), arrayList2.toArray(new ndk[0]));
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

