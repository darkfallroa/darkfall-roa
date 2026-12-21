// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lcy
extends lcs {
    private final SFComponentBorder bbkk;
    private final SFComponentText bbkl;
    public final lda bbkm;
    private final ndk bbkn;
    private final SFControlButton bbko;
    private final lfz bbkp;
    private final krj[] bbkq;
    private final int[] bbkr;
    public final kcy bbks;
    private final ndk bbkt = new lcz(this);
    private boolean Initialized;
    private int bbku;
    private lev bbkv;
    private krg bbkw;
    private int bbkx;
    private int bbky = 4;

    public lcy(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj[] krjArray, int[] nArray, lfz lfz2, ndk ndk2) {
        this(kbr2, string, sFPoint, sFSize, lda2, krjArray, nArray, lfz2, ndk2, null);
    }

    public lcy(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj[] krjArray, int[] nArray, lfz lfz2, ndk ndk2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize, lda2.bblc.bbjh, kdu2);
        this.bbkm = lda2;
        this.bbkn = ndk2;
        this.bbkp = lfz2;
        this.bbkq = krjArray;
        this.bbkr = nArray;
        this.bbko = new lff(kbr2, null, SFPoint.ZERO, sFSize, SFControlButton$Mode.Toggle, lcy.aaa(lda2));
        this.aal(this.bbko);
        this.bbkk = new SFComponentBorder(kbr2, null, SFPoint.ZERO, new SFSize(sFSize.W - lda2.bblf.btyc.W, sFSize.H), lda2.bblb);
        this.bbko.aal(this.bbkk);
        SFRectangle sFRectangle = this.bbkk.getClientRect();
        this.bbkl = new SFComponentText(kbr2, null, sFRectangle.getLocation(), sFRectangle.getSize(), lda2.bble, "");
        this.bbko.aal(this.bbkl);
        this.bbks = new kcy(this.bbkp.aas(SFDimension.VERTICAL));
    }

    public lcy(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj krj2, int n, lfz lfz2, ndk ndk2) {
        this(kbr2, string, sFPoint, sFSize, lda2, new krj[]{krj2}, new int[]{n}, lfz2, ndk2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.pui();
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.puh();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected void pbu() {
        if (this.bbkn != null) {
            this.bbkn.observeEvent();
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        assert (false);
        assert (false);
    }

    @Override
    protected void ptz() {
        this.bbks.dem(this.bbkx);
    }

    @Override
    protected void pty() {
    }

    @Override
    protected SFComponent pua() {
        int n = this.puj();
        SFPoint sFPoint = new SFPoint(0, this.ovu());
        sFPoint = this.axfv.axln.aaa((SFComponent)this, sFPoint);
        this.bbkv = new lev(this.axfv, null, sFPoint, new SFSize(n, this.bbku), this.bbkm.bblh, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.bbkw = new krg(this.axfv, null, SFPoint.ZERO, new SFSize(n, 0), this.bbkm.bblg, this.bbkq, this.bbkr, this.bbkp, this.bbks);
        this.bbkv.pvk().ouf().aaa(this.bbkw);
        return this.bbkv;
    }

    @Override
    protected void bgp(boolean bl) {
        if (bl) {
            this.bbkx = this.bbks.pca();
        }
        this.bbko.bgn(bl);
        this.bgr(bl);
        super.bgp(bl);
        if (!bl) {
            this.bbkw = null;
        }
    }

    @Override
    protected boolean pub() {
        ldl ldl2 = this.bbkv.pvk().aac(SFDimension.VERTICAL);
        SFComponent sFComponent = this.axfv.ozq();
        return ldl2 == null || sFComponent == null || !ldl2.aaq(sFComponent);
    }

    void pug() {
        this.puh();
        if (this.Initialized) {
            this.pbu();
        }
    }

    private void puh() {
        int n = this.bbks.pca();
        if (n == -1) {
            this.bbkl.bdx("");
        } else {
            Object object = this.bbkp.cxb(n);
            String string = (String)this.bbkp.aaa(object, 0);
            this.bbkl.bdx(string);
        }
    }

    private int pbx() {
        return this.bbkp.aas(SFDimension.VERTICAL).getSize();
    }

    public void dih(int n) {
        this.bbky = n;
    }

    private void pui() {
        int n = 0;
        for (krj krj2 : this.bbkq) {
            n = Math.max(n, krj2.aztz.bapz.axkb);
        }
        this.bbku = this.pbx() * n * this.bbky;
        if (this.bbku > this.bbkm.bbli) {
            this.bbku = this.bbkm.bbli;
        }
    }

    private static lfg aaa(lda lda2) {
        return new lfg(lda2.bblc, new lfh[]{new lfh(new int[]{0, lda2.bblf.btyc.W}), new lfh(lda2.bblf.btyc.H)}, new nki[][]{{new nki(lda2.bbld.bbdt), lda2.bblf}}, new SFPoint(0, 0));
    }

    private int puj() {
        int n = 0;
        for (int n2 : this.bbkr) {
            n += n2;
        }
        return n;
    }

    private void bgr(boolean bl) {
        assert (nfe.bpc(bl));
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.bbjw, 40, SFKeyModifier.SetOfNone);
        this.bbks.pbq().aaa(bl, this.bbkt);
    }

    public void puk() {
        this.pui();
    }
}

