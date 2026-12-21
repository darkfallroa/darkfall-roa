// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hxa
extends lay
implements hjg,
jzv {
    final nkm aoyb;
    private final nkh[] aoyc;
    private static final double aoyd = 4.0;
    private final ndk aoye = new hxb(this);
    private boolean Initialized;
    private int aoyf = 0;
    private kvo aoyg;
    kvo aoyh;

    public hxa(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        assert (this.mqn().anuw.otu());
        this.aoyb = new nkm(sFGuiDarkfall.axkj);
        this.aoyc = new nkh[]{sFGuiDarkfall.annr.amtc, sFGuiDarkfall.annr.amtf, sFGuiDarkfall.annr.amtg, sFGuiDarkfall.annr.amth};
        this.aoyg = this.mqp();
        this.aoyh = this.mqp();
        this.aoyh.abw(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
        this.aoyb.skj();
    }

    public boolean aaa(ipi ipi2, boolean bl) {
        return this.mqn().anti.aaa(ipi2, bl, ipi2.ngk());
    }

    @Override
    public final void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint) {
        assert (nfe.ahn(sFPoint));
        this.mqn().anti.aac(hsc2, n, n2);
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        assert (this.Initialized);
        assert (sFComponent != null);
        if (sFComponent instanceof ipi) {
            return true;
        }
        return sFComponent instanceof hjp;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.aoyb.skk();
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected final SFGuiDarkfall mqn() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall mqo() {
        return this.mqn().mfz();
    }

    private kvo mqp() {
        int n = this.aoyf++ % this.aoyc.length;
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, this.ovl(), this.aoyc[n]);
        this.aal(kvo2);
        return kvo2;
    }

    void mqq() {
        if (this.aoyg != null) {
            this.aoyg.ous();
        }
        this.aoyg = this.aoyh;
        this.aoyh = this.mqp();
        this.aoyh.abw(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
    }

    private void bal(boolean bl) {
        this.aoyb.skh().aaa(bl, this.aoye);
    }
}

