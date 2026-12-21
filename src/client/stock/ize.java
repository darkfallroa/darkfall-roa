// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ize
extends kay {
    private final SFComponentText asvg;
    final lez asvh;
    private final lez asvi;
    private final idt asvj;
    private final ndk asvk = new izf(this);
    private final ndk asvl = new izg(this);
    boolean Initialized;

    public static final SFSize aab(SFGuiDarkfall sFGuiDarkfall) {
        int n = sFGuiDarkfall.annr.amoz.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        int n2 = n + 16 + sFGuiDarkfall.annr.amoz.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        int n3 = 16 + sFGuiDarkfall.annr.amoz.H;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        return new SFSize(n2, n3 + 32);
    }

    public ize(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n = sFGuiDarkfall.annr.amoz.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        SFSize sFSize2 = new SFSize(n, 16);
        int n2 = sFGuiDarkfall.annr.amoz.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        SFSize sFSize3 = new SFSize(n2, 32);
        Object object = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), sFSize2, sFGuiDarkfall.annr.ampd);
        this.aal((SFComponent)object);
        object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, 0), sFSize2, sFGuiDarkfall.awud, "You Offer");
        this.aal((SFComponent)object);
        object = new SFComponentInventory(sFGuiDarkfall, null, new SFPoint(0, sFSize2.H), sFGuiDarkfall.annr.amoz, sFGuiDarkfall.awut, sFGuiDarkfall.mfz().aofq.ooq(), null);
        this.aal((SFComponent)object);
        int n3 = sFSize2.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        object = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n3 + 16, 0), sFSize2, sFGuiDarkfall.annr.ampd);
        this.aal((SFComponent)object);
        int n4 = sFSize2.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.asvg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n4 + 16, 0), sFSize2, sFGuiDarkfall.awud, "");
        this.aal(this.asvg);
        int n5 = sFSize2.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        object = new SFComponentInventory(sFGuiDarkfall, null, new SFPoint(n5 + 16, sFSize2.H), sFGuiDarkfall.annr.amoz, sFGuiDarkfall.awut, sFGuiDarkfall.mfz().aofq.oos(), null);
        this.aal((SFComponent)object);
        object = new lbb(sFGuiDarkfall.annr.ampe, SFColorRGBA.COLORSHIFT_NEUTRAL);
        SFComponent sFComponent = new laz(sFGuiDarkfall, null, new SFPoint(0, sFSize2.H + sFGuiDarkfall.annr.amoz.H), sFSize3, (lbb)object);
        this.aal(sFComponent);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        SFPoint sFPoint2 = new SFPoint(4, 0);
        int n6 = sFSize3.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.asvh = new lez((kbr)sFGuiDarkfall, null, sFPoint2, new SFSize(n6 - 4, sFSize3.H), sFGuiDarkfall.awys, "Accept");
        sFComponent.aal(this.asvh);
        int n7 = sFSize3.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        sFComponent = new laz(sFGuiDarkfall, null, new SFPoint(n7 + 16, sFSize2.H + sFGuiDarkfall.annr.amoz.H), sFSize3, (lbb)object);
        this.aal(sFComponent);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        SFPoint sFPoint3 = new SFPoint(4, 0);
        int n8 = sFSize3.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.asvi = new lez((kbr)sFGuiDarkfall, null, sFPoint3, new SFSize(n8 - 4, sFSize3.H), sFGuiDarkfall.awys, "Accepted");
        sFComponent.aal(this.asvi);
        this.asvi.bga(true);
        sFComponent = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(sFSize2.W, 0), sFGuiDarkfall.annr.ampf.btxx, sFGuiDarkfall.annr.ampf);
        this.aal(sFComponent);
        int n9 = sFSize3.W;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.asvj = new idt(sFGuiDarkfall, null, new SFPoint(n9 + 16 + sFSize3.W - sFGuiDarkfall.annr.ampb.W, sFSize2.H + sFGuiDarkfall.annr.amoz.H + (sFSize3.H - sFGuiDarkfall.annr.ampb.H) / 2), sFGuiDarkfall.annr.ampb, false, nfb.bqtr, this.nqp());
        this.aal(this.asvj);
    }

    private nlg nqp() {
        jqm jqm2 = this.nqr().aofq;
        return nfb.bqts.aad(new nmf(jqm2.oov()), new nmf(jqm2.oow()));
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.imx();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        if (this.nqr().aofq.oou()) {
            return this.nqq().axlc;
        }
        return super.mpq();
    }

    void imx() {
        jqm jqm2 = this.nqr().aofq;
        this.asvh.bgn(jqm2.oor());
        this.asvj.bar(jqm2.oov() > jqm2.oow());
        this.asvj.aai(this.nqp());
        nlg nlg2 = jqm2.oox();
        this.asvg.bdx(nfb.brdp.aad(nlg2).fjh());
        boolean bl = jqm2.oot();
        this.asvi.bew(!bl);
        this.asvi.bgn(bl);
        this.asvi.setText(nfb.brdq.aad(nlg2).fjh());
        if (this.nqq().mgd()) {
            this.axfv.pal();
        }
    }

    protected final SFGuiDarkfall nqq() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nqr() {
        return this.nqq().mfz();
    }

    private void bal(boolean bl) {
        this.nqr().aofq.ooo().aaa(bl, this.asvl);
        this.asvh.pti().aaa(bl, this.asvk);
    }
}

