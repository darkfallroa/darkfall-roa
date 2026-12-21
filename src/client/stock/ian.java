// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFCursor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ian
extends laz {
    private final lhk apjf;
    final lgt apjg;
    private final ndk apjh = new iao(this);
    private boolean Initialized;
    private boolean apji;

    @Override
    protected int aaa(SFDimension sFDimension, int n) {
        return 0;
    }

    public ian(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iap iap2, lgt lgt2, SFGUID sFGUID) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, iap2.apjl);
        this.apjg = lgt2;
        this.apjf = new lhk((lhy)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGUID);
        this.aal(this.apjf);
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        return 16;
    }

    public final void bbu(boolean bl) {
        if (bl == this.apji) {
            return;
        }
        this.apji = bl;
        if (!this.apji) {
            this.moy();
        }
    }

    public final void bbv(boolean bl) {
        this.apjg.bar(bl);
    }

    public final void muj() {
        lni lni2 = new lni(768, 0, 0, 0, 0);
        this.apjg.aaa(lni2);
    }

    public final void muk() {
        lni lni2 = new lni(769, 0, 0, 0, 0);
        this.apjg.aaa(lni2);
    }

    public final void mul() {
        lni lni2 = new lni(770, 0, 0, 0, 0);
        this.apjg.aaa(lni2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
        this.moy();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void mum() {
        assert (this.Initialized);
        super.mum();
        if (!this.apji) {
            this.moy();
        }
    }

    @Override
    public boolean cww(int n) {
        if (this.mun()) {
            return true;
        }
        this.apjg.aaa(this.ovk(), n);
        return true;
    }

    @Override
    public void lxy() {
        assert (this.Initialized);
        if (this.mun()) {
            return;
        }
        this.apjg.aaf(this.ovk());
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        if (this.mun()) {
            return;
        }
        if (this.axfv.paf()) {
            this.apjg.aad(this.ovk());
        } else {
            this.apjg.aad(this.ovk());
        }
    }

    @Override
    public void lxz() {
        assert (this.Initialized);
        if (this.mun()) {
            return;
        }
        this.apjg.aae(this.ovk());
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        assert (nfe.ahn(set2));
        if (this.mun()) {
            return true;
        }
        this.apjg.aaa(this.ovk(), n, bl);
        return true;
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (this.mun()) {
            return true;
        }
        this.apjg.aab(this.ovk(), n);
        return true;
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        int n = this.apjg.getCursorType();
        switch (n) {
            case 0: {
                return this.axfv.axkn;
            }
            case 1: {
                return this.axfv.axkp;
            }
            case 2: {
                return this.axfv.axlb;
            }
            case 3: {
                return this.axfv.axlc;
            }
        }
        return this.axfv.axkn;
    }

    private boolean mun() {
        lni lni2 = this.muo().pyc();
        if (lni2 == null) {
            return false;
        }
        if (lni2.bdtm >= 512 && lni2.bdtm <= 522) {
            float f = SFDarkfallConfig.bpjc;
            SFPoint sFPoint = new SFPoint((int)((float)(lni2.bdto & 0xFFFF) / f), (int)((float)(lni2.bdto >> 16) / f));
            sFPoint = this.abi(sFPoint);
            lni2 = new lni(lni2.bdtm, lni2.bdtn, sFPoint.X | sFPoint.Y << 16, sFPoint.X, sFPoint.Y);
        }
        this.apjg.aaa(lni2);
        return true;
    }

    private void moy() {
        SFRectangle sFRectangle = this.aah(this.ows());
        SFRectangle sFRectangle2 = new SFRectangle(SFPoint.ZERO, this.apjg.lzf());
        SFRectangle sFRectangle3 = this.aah(sFRectangle2);
        SFSize sFSize = this.axfv.axln.ovl();
        if (sFRectangle.X == 0 && sFRectangle3.X < 0) {
            sFRectangle.X += sFRectangle3.X;
            sFRectangle.W -= sFRectangle3.X;
        }
        if (sFRectangle.Y == 0 && sFRectangle3.Y < 0) {
            sFRectangle.Y += sFRectangle3.Y;
            sFRectangle.H -= sFRectangle3.Y;
        }
        if (sFRectangle.X + sFRectangle.W == sFSize.W && sFRectangle3.X + sFRectangle3.W > sFSize.W) {
            sFRectangle.W = this.ovj().ovl().W;
        }
        if (sFRectangle.Y + sFRectangle.H == sFSize.H && sFRectangle3.Y + sFRectangle3.H > sFSize.H) {
            sFRectangle.H = this.ovj().ovl().H;
        }
        sFRectangle = this.aag(sFRectangle);
        sFRectangle = sFRectangle.newIntersection(sFRectangle2);
        this.apjf.aai(sFRectangle);
        SFRectangle sFRectangle4 = this.ovj().ows();
        sFRectangle4.X = sFRectangle.X;
        sFRectangle4.Y = sFRectangle.Y;
        this.apjg.aaa(sFRectangle4);
    }

    protected final SFGuiDarkfall muo() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void ahp(boolean bl) {
        this.apjg.lzc().aaa(bl, this.apjh);
    }
}

