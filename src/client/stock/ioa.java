// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ioa
extends kvo {
    private final hsc arff;
    private final String arfg;
    private final SFPoint arfh;
    private final SFSize arfi;
    private boolean arfj;
    private kvo arfk;
    private nkh arfl;
    private nkh arfm;
    final /* synthetic */ SFComponentInventoryEnchantingNew arfn;

    public ioa(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, hsc hsc2, String string2) {
        this.arfn = sFComponentInventoryEnchantingNew;
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, nkh2);
        this.arfj = false;
        this.arfk = null;
        this.arfl = null;
        this.arfm = null;
        this.arff = hsc2;
        this.arfg = string2;
        this.arfh = sFPoint;
        this.arfi = sFSize;
    }

    public void aaa(kvo kvo2, nkh nkh2, nkh nkh3) {
        this.arfk = kvo2;
        this.arfl = nkh2;
        this.arfm = nkh3;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.arfj = true;
    }

    @Override
    public void mgl() {
        super.mgl();
        this.arfj = false;
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.arfj) {
            this.arfj = false;
            this.arfn.aat(this.arff);
        }
    }

    @Override
    public void mug() {
        super.mug();
        if (this.arfk != null && this.arfm != null) {
            this.arfk.aag(this.arfm);
        }
        this.aak(new SFSize(this.arfi.W + 8, this.arfi.H + 8));
        this.abk(new SFPoint(this.arfh.X - 4, this.arfh.Y - 4));
        if (this.arfn.arcv != null) {
            this.arfn.arcv.bdx(this.arfg);
        }
    }

    @Override
    public void muh() {
        super.muh();
        if (this.arfk != null && this.arfl != null) {
            this.arfk.aag(this.arfl);
        }
        this.aak(this.arfi);
        this.abk(this.arfh);
        if (this.arfn.arcv != null) {
            this.arfn.arcv.bdx(nfb.brhw.fjh());
        }
    }

    @Override
    public void lzu() {
        LinkedList linkedList = new LinkedList();
        this.arfn.nde().aaa(this.arff, this.arff.aobs, linkedList);
        this.arfn.nde().aaa(this.arff.aobs.fja(), linkedList);
    }

    @Override
    public SFCursor mpq() {
        return this.arfn.nde().axkp;
    }
}

