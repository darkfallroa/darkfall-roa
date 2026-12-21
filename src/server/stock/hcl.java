// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hcl
extends hfa {
    private final ljj[] Ue;
    private final gh[] hSW;
    private final ljj hSX;
    private final ljj hSY;
    private final String hSZ;
    private final fog hTa;
    private final boolean hTb;
    private final hkk cNW;
    private final Object fzN;
    private final hcz hTc;
    private final hcz hTd = new cjh(this);
    private final hcz hTe = new cji(this);
    private final hcz hTf = new cjf(this);
    private final hcz cOd = new cjg(this);
    private final kii baV = new cjc(this);
    private final kii Wd = new cje(this);
    private final hcz[] hTg = new hcz[]{this.hTd, this.hTe, this.hTf};
    private boolean Initialized;
    private boolean hTh;
    private ljj hTi;

    public static SFSize a(hnf hnf2, String string, String string2, fog fog2, ljj[] ljjArray, String string3, int n2) {
        return hcl.b((hnf)hnf2, (String)string, (String)string2, (fog)fog2, (ljj[])ljjArray, (String)string3, (int)n2).ang;
    }

    public hcl(hnf hnf2, String string, SFPoint sFPoint, fog fog2, String string2, String string3, ljj[] ljjArray, String string4, boolean bl2, Object object, ljj ljj2, ljj ljj3, hcz hcz2, int n2) {
        this(hnf2, string, sFPoint, fog2, hcl.b(hnf2, string2, string3, fog2, ljjArray, string4, n2), string2, string3, ljjArray, string4, bl2, object, ljj2, ljj3, hcz2);
    }

    private hcl(hnf hnf2, String string, SFPoint sFPoint, fog fog2, jpt jpt2, String string2, String string3, ljj[] ljjArray, String string4, boolean bl2, Object object, ljj ljj2, ljj ljj3, hcz hcz2) {
        super(hnf2, string, sFPoint, jpt2.ang, fog2.end);
        dck dck2;
        assert (ljjArray != null);
        this.hSZ = string4;
        this.hTa = fog2;
        this.Ue = ljjArray;
        this.hSX = ljj2;
        this.hSY = ljj3;
        this.hTc = hcz2;
        this.fzN = object;
        this.hTb = bl2;
        if (jpt2.jNB.W != 0) {
            dck2 = new dck(hnf2, null, jpt2.jNB.getLocation(), jpt2.jNB.getSize(), this.hTa.gkc, string2);
            this.c(dck2);
        }
        if (jpt2.jNC.W != 0) {
            dck2 = new dck(hnf2, null, jpt2.jNC.getLocation(), jpt2.jNC.getSize(), this.hTa.Vi, string3);
            this.c(dck2);
        }
        this.hSW = new gh[this.Ue.length];
        for (int i2 = 0; i2 < this.Ue.length; ++i2) {
            this.hSW[i2] = new bua(hnf2, null, jpt2.jNH[i2].getLocation(), jpt2.jNH[i2].getSize(), SFControlButton$Mode.Click, this.hTa.dEw, this.Ue[i2].dJi.h());
            this.hSW[i2].eB().a(true, this.hTg[i2]);
            this.c(this.hSW[i2]);
        }
        if (this.hSZ != null) {
            this.cNW = new hkk(hnf2, (String)null, jpt2.jNI.getLocation(), jpt2.jNI.getSize(), this.hTa.gkd, this.hSZ);
            this.cNW.eB().a(true, this.cOd);
            this.c(this.cNW);
            this.cNW.p(this.hTb);
        } else {
            this.cNW = null;
        }
    }

    public final boolean boj() {
        return this.hTh;
    }

    public final Object aHR() {
        return this.fzN;
    }

    public final ljj aOa() {
        return this.hTi;
    }

    public final void accept() {
        assert (this.Initialized);
        this.a(this.hSX);
    }

    public final void cancel() {
        assert (this.Initialized);
        this.a(this.hSY);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    protected final kca bok() {
        return (kca)this.aFV();
    }

    private static jpt b(hnf hnf2, String string, String string2, fog fog2, ljj[] ljjArray, String string3, int n2) {
        SFRectangle sFRectangle;
        SFRectangle sFRectangle2;
        int n3;
        int n4;
        SFSize sFSize;
        int n5 = fog2.dEw.avP().H;
        int n6 = fog2.dEw.avP().W / 2;
        SFSize sFSize2 = string == null ? SFSize.llm : hnf2.c(fog2.gkc.axJ, string);
        SFSize sFSize3 = sFSize = string2 == null ? SFSize.llm : hnf2.c(fog2.Vi.axJ, string2);
        if (sFSize2.W > n2 || sFSize.W > n2) {
            n4 = hnf2.c(fog2.gkc.axJ, string, true, n2, true);
            sFSize2 = new SFSize(n2, n4);
            n4 = hnf2.c(fog2.Vi.axJ, string2, true, n2, true);
            sFSize = new SFSize(n2, n4);
        }
        n4 = 0;
        int n7 = fog2.gkb.H;
        int[] nArray = new int[ljjArray.length];
        for (int i2 = 0; i2 < ljjArray.length; ++i2) {
            if (i2 > 0) {
                n4 += n6;
            }
            SFSize sFSize4 = hnf2.b(fog2.dEw.eqb.axJ, ljjArray[i2].dJi.h());
            SFSize sFSize5 = fog2.dEw.d(sFSize4);
            nArray[i2] = Math.max(fog2.gkb.W, sFSize5.W);
            n4 += nArray[i2];
            n7 = Math.max(n7, sFSize5.H);
        }
        SFSize sFSize6 = null;
        if (string3 != null) {
            sFSize6 = hkk.a(hnf2, fog2.gkd, string3);
        }
        if (n4 > (n3 = Math.max(sFSize2.W, sFSize.W))) {
            n3 = n4;
        }
        if (sFSize6 != null && sFSize6.W > n3) {
            n3 = sFSize6.W;
        }
        int n8 = n6;
        int n9 = n5;
        if (sFSize2.W == 0) {
            sFRectangle2 = new SFRectangle();
        } else {
            sFRectangle2 = new SFRectangle(n8, n9, n3, sFSize2.H);
            n9 += sFSize2.H;
            n9 += n5;
        }
        if (sFSize.W == 0) {
            sFRectangle = new SFRectangle();
        } else {
            sFRectangle = new SFRectangle(n8, n9, n3, sFSize.H);
            n9 += sFSize.H;
            n9 += n5;
        }
        n8 = n6 + (n3 - n4) / 2;
        SFRectangle[] sFRectangleArray = new SFRectangle[ljjArray.length];
        for (int i3 = 0; i3 < ljjArray.length; ++i3) {
            if (i3 > 0) {
                n8 += n6;
            }
            sFRectangleArray[i3] = new SFRectangle(n8, n9, nArray[i3], n7);
            n8 += nArray[i3];
        }
        n9 += n7;
        n9 += n5;
        SFRectangle sFRectangle3 = null;
        if (sFSize6 != null) {
            n8 = n6 + (n3 - sFSize6.W) / 2;
            sFRectangle3 = new SFRectangle(n8, n9, sFSize6);
            n9 += sFSize6.H;
            n9 += n5;
        }
        SFSize sFSize7 = new SFSize(n6 + n3 + n6, n9);
        return new jpt(sFSize7, sFRectangle2, sFRectangle, n5, sFSize, sFSize6, n6, sFRectangleArray, sFRectangle3);
    }

    private void a(ljj ljj2) {
        this.hTi = ljj2;
        this.hTc.w();
    }

    private void d(boolean bl2) {
        this.a(bl2, this.baV, 13, SFKeyModifier.SetOfNone);
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ boolean a(hcl hcl2) {
        return hcl2.Initialized;
    }

    static /* synthetic */ ljj[] b(hcl hcl2) {
        return hcl2.Ue;
    }

    static /* synthetic */ void a(hcl hcl2, ljj ljj2) {
        hcl2.a(ljj2);
    }

    static /* synthetic */ boolean a(hcl hcl2, boolean bl2) {
        hcl2.hTh = bl2;
        return hcl2.hTh;
    }

    static /* synthetic */ boolean c(hcl hcl2) {
        return hcl2.hTh;
    }

    static /* synthetic */ hkk d(hcl hcl2) {
        return hcl2.cNW;
    }

    static /* synthetic */ gh[] e(hcl hcl2) {
        return hcl2.hSW;
    }
}

