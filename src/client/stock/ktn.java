// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ktn
extends kay {
    private final String badf;
    private final int cerx;
    private final boolean cery;
    private boolean badp;
    private int cerz;
    private int cesa;
    final /* synthetic */ krv badg;

    ktn(krv krv2, SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint, SFSize sFSize, String string, boolean bl) {
        this.badg = krv2;
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.badf = string;
        this.cerx = n;
        this.cery = bl;
        int n2 = 22;
        int n3 = 8;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(3, sFSize.H), sFGuiDarkfall.annr.awhl);
        kvo2.abw(krv.cerh);
        kvo2.bew(!bl);
        this.aal(kvo2);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, 3), new SFSize(Math.max(20, sFSize.W - n3 - n2 - 4), sFSize.H - 6), sFGuiDarkfall.awvu, string);
        this.aal(sFComponentText);
        kwa kwa2 = new kwa(sFGuiDarkfall, null, 0, new SFPoint(sFSize.W - n2 - 2, 1), new SFSize(n2, sFSize.H - 2), sFGuiDarkfall.awvu, "X");
        kwa2.ppt().aaa(true, new kto(this, krv2, string));
        this.aal(kwa2);
        if (bl) {
            this.abo(krv.cerf);
        }
    }

    @Override
    public void lyq() {
        if (this.badg.azuh != null && this.badg.azuh.okr()) {
            return;
        }
        this.oxc();
        this.cesa = this.ovo();
        this.cerz = 0;
        this.badp = true;
        this.ovx();
        super.lyq();
    }

    @Override
    public void lxy() {
        if (this.badp && this.axfv.pad() && this.oxe()) {
            this.cerz = this.axfv.pai().Y;
            this.ddv(this.cesa + this.cerz);
            return;
        }
        super.lxy();
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.oxe()) {
            this.oxd();
        }
        if (!this.badp) {
            return;
        }
        this.badp = false;
        if (this.badg.azuh == null) {
            this.ddv(this.cesa);
            return;
        }
        int n = Math.round((float)this.cerz / 24.0f);
        if (n != 0) {
            if (!this.badg.azuh.akx(this.cerx, this.cerx + n)) {
                this.ddv(this.cesa);
            }
        } else {
            this.ddv(this.cesa);
            this.badg.azuh.bcj(this.badf);
        }
    }

    @Override
    public void mug() {
        super.mug();
        if (!this.cery && !this.badp) {
            this.abo(krv.cerg);
        }
    }

    @Override
    public void muh() {
        super.muh();
        if (!this.cery) {
            this.abo(SFColorFactory$Color.TRANSPARENT.getColor());
        }
    }
}

