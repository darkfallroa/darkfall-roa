// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFDocumentOptionsMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hwt
extends hwe {
    private boolean Initialized;

    public hwt(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFSize sFSize2, ndk ndk2, boolean bl, ndk ndk3, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anpi, new ked(sFGuiDarkfall.annr.amzc, sFSize2), new hvc(nlg2), new kec(ndk2), new hvd(true), new hva(bl), new huz(ndk3));
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.imx();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        SFComponent sFComponent = this.pcu();
        SFComponent sFComponent2 = this.oxr();
        if (sFComponent != null && sFComponent2 != null && sFComponent2 != sFComponent && !sFComponent2.ovz()) {
            this.aar(sFComponent);
        }
        super.lyq();
    }

    @Override
    protected hnc aaa(SFDocumentOptionsMap sFDocumentOptionsMap) {
        SFGuiDarkfall sFGuiDarkfall = this.mqf();
        Objects.requireNonNull(this.mqf().annr);
        return new hne(sFGuiDarkfall, null, SFPoint.ZERO, 396, (hon)sFDocumentOptionsMap);
    }

    @Override
    protected nlg mqd() {
        return nfb.bqsi;
    }

    @Override
    protected SFDocumentOptionsMap mqe() {
        return this.mqf().anvb.mcx();
    }

    private void imx() {
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }

    @Override
    public boolean cww(int n) {
        if (this.pcu() != null && this.pcu().own()) {
            return this.pcu().ddz(n);
        }
        return super.cww(n);
    }
}

