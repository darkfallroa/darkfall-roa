// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

abstract class izv {
    boolean amkw;
    protected final int asxr;
    protected final kvo asxs;
    protected final SFComponentText asxt;
    protected final SFComponentText asxu;
    protected kvo aswu;
    protected final SFComponentText asxv;
    protected ldc cuwo;
    protected sdy cuwp;
    boolean cuwq;
    private final ndk cuwr = new izw(this);
    protected hry apyr;
    protected hsc aoly;
    private final ndk asxw = new sdx(this);
    static final /* synthetic */ boolean asxx;
    final /* synthetic */ izt asxy;

    public izv(izt izt2, int n, kwy kwy2, kwy kwy3) {
        this.asxy = izt2;
        this.asxr = n;
        this.asxs = new kvo(izt2.axfv, null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        izt2.aal(this.asxs);
        this.asxt = new SFComponentText(izt2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy2, "");
        izt2.aal(this.asxt);
        this.asxu = new SFComponentText(izt2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy3, "");
        this.asxv = new SFComponentText(izt2.axfv, null, SFPoint.ZERO, SFSize.btwg, izt2.asxl.asyi, "");
        izt2.aal(this.asxv);
        this.amkw = true;
    }

    public void dispose() {
        if (!asxx && !this.amkw) {
            throw new AssertionError();
        }
        if (this.aoly != null) {
            this.aoly = null;
        }
        if (this.cuwo != null) {
            this.cuwo.ous();
            this.cuwo = null;
            this.cuwp = null;
        }
        this.asxv.ous();
        this.asxs.ous();
        this.aswu.ous();
        this.asxt.ous();
        this.asxu.ous();
        this.amkw = false;
    }

    protected final void aax(SFRectangle sFRectangle) {
        sdy sdy2 = (sdy)this.asxy.cuwm.get(this.apyr.Type);
        if (sdy2 == null) {
            if (this.cuwo != null) {
                this.cuwo.ous();
                this.cuwo = null;
                this.cuwp = null;
            }
            return;
        }
        if (this.cuwo != null && !sdy2.aaa(this.cuwp)) {
            this.cuwo.ous();
            this.cuwo = null;
            this.cuwp = null;
        }
        SFRectangle sFRectangle2 = new SFRectangle(sFRectangle.X, sFRectangle.Y - 5, 146, 24);
        if (this.cuwo == null) {
            this.cuwo = new ldc(this.asxy.axfv, null, sFRectangle2.getLocation(), new SFSize(146, 24), this.asxy.nrb().axcm, this.asxy.nrb().axci, 146, this.cuwr);
            this.asxy.aal(this.cuwo);
        }
        this.cuwq = true;
        if (this.cuwp == null || !Arrays.equals(this.cuwp.cuww, sdy2.cuww)) {
            this.cuwo.bbll.pwi();
            for (int i = 0; i < sdy2.cuww.length; ++i) {
                this.cuwo.bbll.bef(sdy2.cuww[i]);
            }
            this.cuwo.puk();
        }
        if (this.cuwo.bbks.pca() != sdy2.cuwx) {
            this.cuwo.bbks.dem(sdy2.cuwx);
        }
        this.cuwq = false;
        this.cuwp = sdy2;
        this.cuwo.aai(sFRectangle2);
        this.asxt.aai(new SFRectangle(sFRectangle.X, sFRectangle.Y, 0, 0));
    }

    private void bdh(boolean bl) {
    }

    public final void aaa(hry hry2, int n, int n2, int n3, int[] nArray, int n4, int n5) {
        if (!asxx && !this.amkw) {
            throw new AssertionError();
        }
        if (!asxx && !nfe.dwt(n)) {
            throw new AssertionError();
        }
        if (!nle.aaj(hry2, this.apyr)) {
            this.apyr = hry2;
            this.aoly = (hsc)hry2.aaa(null, SFGUID.DUMMY_GUID);
            this.asxt.bdx(hry2.miq().fjh());
            if (this.aswu != null) {
                this.aswu.ous();
            }
            float f = 26.0f;
            SFSize sFSize = new SFSize((int)f, (int)f);
            this.aswu = new kvo((kbr)this.asxy.nrb(), null, SFPoint.ZERO, sFSize, this.apyr.fja());
            if (this.apyr.fja().btxx.W > (int)f) {
                float f2 = f / (float)this.apyr.fja().btxx.W;
                float f3 = f / (float)this.apyr.fja().btxx.H;
                this.aswu.abi(f2, f3);
            }
            this.asxy.aal(this.aswu);
        }
        int n6 = n2 + 11;
        int n7 = n3 + 3;
        if (n % 2 != 0) {
            n6 += 198;
            n7 = n3 - n5 + 3;
        }
        if (n > 1) {
            n7 -= n5 + 31;
        }
        SFRectangle sFRectangle = new SFRectangle(n6, n7, 196, 34);
        this.aae(sFRectangle);
        sFRectangle.X -= 25;
        this.asxs.aai(sFRectangle);
        this.asxs.aag(jze.awql);
        sFRectangle.W = 0;
        for (int i = 0; i < nArray.length; ++i) {
            sFRectangle.X += sFRectangle.W - 3;
            sFRectangle.Y -= 5;
            sFRectangle.W = nArray[i];
            this.aaa(i, new SFRectangle(sFRectangle));
        }
    }

    protected final void abi(SFColorRGBA sFColorRGBA) {
    }

    protected void aae(SFRectangle sFRectangle) {
        if (!asxx && !this.amkw) {
            throw new AssertionError();
        }
        if (!asxx && !nfe.ahn(sFRectangle)) {
            throw new AssertionError();
        }
    }

    protected abstract void aaa(int var1, SFRectangle var2);

    static {
        asxx = !izt.class.desiredAssertionStatus();
    }
}

