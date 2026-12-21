// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

abstract class bll {
    private boolean bO;
    protected final int cDg;
    protected final att cDh;
    protected final dck cDi;
    protected final dck cDj;
    protected att cDk;
    protected final dck cDl;
    protected aur cDm;
    protected clk KN;
    private final hcz cDn = new afu(this);
    static final /* synthetic */ boolean s;
    final /* synthetic */ gto cDo;

    public bll(gto gto2, int n2, evp evp2, evp evp3) {
        this.cDo = gto2;
        this.cDg = n2;
        this.cDh = new att(gto2.fvt, (String)null, SFPoint.ZERO, SFSize.llm, lzk.lEn);
        gto2.c(this.cDh);
        this.cDi = new dck(gto2.fvt, null, SFPoint.ZERO, SFSize.llm, evp2, "");
        gto2.c(this.cDi);
        this.cDj = new dck(gto2.fvt, null, SFPoint.ZERO, SFSize.llm, evp3, "");
        gto2.c(this.cDj);
        this.cDl = new dck(gto2.fvt, null, SFPoint.ZERO, SFSize.llm, gto.a((gto)gto2).ao, "");
        gto2.c(this.cDl);
        this.bO = true;
    }

    public void dispose() {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (this.KN != null) {
            this.de(false);
            this.KN = null;
        }
        this.cDl.remove();
        this.cDh.remove();
        this.cDk.remove();
        this.cDi.remove();
        this.cDj.remove();
        this.bO = false;
    }

    private void de(boolean bl2) {
        if (bl2 != this.KN.gO().a(this.cDn)) {
            this.KN.gO().a(bl2, this.cDn);
        }
    }

    public final void a(aur aur2, int n2, int n3, int n4, int[] nArray, int n5, int n6) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (!s && !kax.Gm(n2)) {
            throw new AssertionError();
        }
        if (!eoq.f(aur2, this.cDm)) {
            if (this.KN != null) {
                this.de(false);
            }
            this.cDm = aur2;
            this.KN = (clk)aur2.a(null, SFGUID.DUMMY_GUID);
            this.cDi.D(aur2.aDl().h());
            this.cDj.D(aur2.bHg().h());
            if (this.cDk != null) {
                this.cDk.remove();
            }
            float f2 = 32.0f;
            SFSize sFSize = new SFSize((int)f2, (int)f2);
            this.cDk = new att((hnf)this.cDo.cM(), (String)null, SFPoint.ZERO, sFSize, this.cDm.kS());
            if (this.cDm.kS().ang.W > (int)f2) {
                float f3 = f2 / (float)this.cDm.kS().ang.W;
                float f4 = f2 / (float)this.cDm.kS().ang.H;
                this.cDk.d(f3, f4);
            }
            if (this instanceof bwv) {
                this.cDk.b(lzk.lEn);
            }
            this.cDo.c(this.cDk);
        }
        djv djv2 = SFColorRGBA.COLORSHIFT_NEUTRAL;
        djv2 = new SFRectangle(n3, n4, n5, n6);
        this.a((SFRectangle)djv2);
        ((SFRectangle)djv2).Y -= 2;
        this.cDh.j((SFRectangle)djv2);
        if (this instanceof cyf) {
            this.cDh.b(this.cDo.getSelectedItem() == aur2 ? gto.a((gto)this.cDo).ap : agd.aty);
            ((SFRectangle)djv2).W = 0;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                ((SFRectangle)djv2).X += ((SFRectangle)djv2).W - 6;
                ((SFRectangle)djv2).Y -= 7;
                ((SFRectangle)djv2).W = nArray[i2];
                this.a(i2, new SFRectangle((SFRectangle)djv2));
            }
        } else {
            this.cDh.b(this.cDo.getSelectedItem() == aur2 ? agd.atz : agd.atz);
            ((SFRectangle)djv2).W = 0;
            for (int i3 = 0; i3 < nArray.length; ++i3) {
                ((SFRectangle)djv2).X += ((SFRectangle)djv2).W + 16;
                ((SFRectangle)djv2).Y += 0;
                ((SFRectangle)djv2).W = nArray[i3];
                this.a(i3, new SFRectangle((SFRectangle)djv2));
            }
        }
    }

    protected final void b(SFColorRGBA sFColorRGBA) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        this.cDh.b(sFColorRGBA);
        this.cDk.b(sFColorRGBA);
        this.cDi.b(sFColorRGBA);
        this.cDj.b(sFColorRGBA);
    }

    protected void a(SFRectangle sFRectangle) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (!s && !kax.bz(sFRectangle)) {
            throw new AssertionError();
        }
    }

    protected abstract void a(int var1, SFRectangle var2);

    static /* synthetic */ boolean a(bll bll2) {
        return bll2.bO;
    }

    static {
        s = !gto.class.desiredAssertionStatus();
    }
}

