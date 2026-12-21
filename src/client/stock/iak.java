// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iak
extends kay {
    private kvo apiz;
    private final ndk apja = new ial(this);
    private final ndk apjb = new iam(this);

    public iak(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, SFSize.btwg);
        this.apiz = new kvo(this.axfv, null, SFPoint.ZERO, this.lyt().annr.amtj.btxx, this.lyt().annr.amtj);
        this.ahp(true);
    }

    void bbs(boolean bl) {
        this.apiz.aag(bl ? this.lyt().annr.amtj : this.lyt().annr.amti);
        this.lyt().aaa((nkh)null, (SFComponent)this.apiz);
    }

    void mui() {
        nkh nkh2;
        SFComponent sFComponent = this.lyt().ozx();
        if (sFComponent != null && sFComponent instanceof kvo && (nkh2 = ((kvo)sFComponent).pph()).aam(this.apiz.pph())) {
            this.lyt().ozs();
        }
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    public void cne() {
        this.mui();
        if (this.apiz != null) {
            this.apiz.ous();
        }
        this.bbt(false);
        this.ahp(false);
        super.cne();
    }

    void bbt(boolean bl) {
        if (this.axfv.oyv().aaa(this.apjb) != bl) {
            this.axfv.oyv().aaa(bl, this.apjb);
        }
    }

    private void ahp(boolean bl) {
        this.lyt().anuw.otv().aaa(bl, this.apja);
    }
}

