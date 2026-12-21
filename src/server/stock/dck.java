// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class dck
extends ifs {
    private final boolean eoe;
    private boolean Initialized;
    private evp eof;
    private String bD;
    private List eog;

    public dck(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, evp evp2, String string2) {
        this(hnf2, string, sFPoint, sFSize, evp2, string2, true);
    }

    public dck(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, evp evp2, String string2, boolean bl2) {
        super(hnf2, string, sFPoint, sFSize, hnf2.bsY().eu());
        assert (evp2 != null);
        assert (string2 != null);
        this.eof = evp2;
        this.bD = string2;
        this.eoe = bl2;
        this.aos().a(this.eof);
        this.eog = new ArrayList();
        this.eog.add("");
        this.aow();
    }

    public final gc aos() {
        return (gc)((Object)this.eu());
    }

    public final boolean aot() {
        return this.eof instanceof hbq;
    }

    public final int getLineCount() {
        return this.eog.size();
    }

    public final String bZ(int n2) {
        return (String)this.eog.get(n2);
    }

    public final int nw(int n2) {
        int n3 = ((String)this.eog.get(n2)).length();
        if (n2 < this.eog.size() - 1) {
            --n3;
        }
        return n3;
    }

    public final String getText() {
        return this.bD;
    }

    public final boolean D(String string) {
        assert (string != null);
        if (string.equals(this.bD)) {
            return false;
        }
        this.bD = string;
        this.aow();
        return true;
    }

    public final evp aou() {
        assert (this.Initialized);
        return this.eof;
    }

    public int aov() {
        return this.fvt.b((dhe)this.eof.axJ, (String)"Gg").H;
    }

    public SFPoint nx(int n2) {
        int n3;
        int n4 = 0;
        for (n3 = 0; n3 < this.eog.size(); ++n3) {
            int n5 = n4 + ((String)this.eog.get(n3)).length();
            if (n3 == this.eog.size() - 1 ? n2 <= n5 : n2 < n5) break;
            n4 = n5;
        }
        if (n3 >= this.eog.size()) {
            n3 = this.eog.size() - 1;
        }
        return new SFPoint(n2 - n4, n3);
    }

    public int l(SFPoint sFPoint) {
        int n2 = 0;
        for (int i2 = 0; i2 < sFPoint.Y && i2 < this.eog.size(); ++i2) {
            int n3 = ((String)this.eog.get(i2)).length();
            n2 += n3;
        }
        return n2 += sFPoint.X;
    }

    public SFPoint m(SFPoint sFPoint) {
        int n2 = sFPoint.Y;
        if (n2 >= this.eog.size()) {
            n2 = this.eog.size() - 1;
        }
        int n3 = this.o((String)this.eog.get(n2), sFPoint.X);
        n2 *= this.aov();
        ilv ilv2 = (ilv)this.eof;
        switch (ilv2.axN) {
            case TOP: {
                break;
            }
            case BOTTOM: {
                n2 += this.getHeight() - n2;
                break;
            }
            case MIDDLE: {
                n2 += (this.getHeight() - n2) / 2;
                break;
            }
            default: {
                assert (false) : ilv2.axN;
                break;
            }
        }
        return new SFPoint(n3, n2);
    }

    public SFPoint n(SFPoint sFPoint) {
        int n2 = sFPoint.Y / this.aov();
        if (n2 >= this.eog.size()) {
            n2 = this.eog.size() - 1;
        }
        String string = (String)this.eog.get(n2);
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = this.nw(n2);
        while (n5 < n6) {
            n4 = this.o(string, n3);
            if (n4 >= sFPoint.X) {
                n6 = n3;
            } else {
                n5 = n3 + 1;
            }
            n3 = (n5 + n6) / 2;
        }
        if (n3 > 0 && (n4 = this.o(string, n3)) > sFPoint.X) {
            n5 = n4 - sFPoint.X;
            assert (n5 > 0);
            n6 = this.o(string, n3 - 1);
            assert (n6 <= sFPoint.X);
            if (sFPoint.X - n6 < n5) {
                --n3;
            }
        }
        return new SFPoint(n3, n2);
    }

    public SFPoint ny(int n2) {
        SFPoint sFPoint = this.nx(n2);
        SFPoint sFPoint2 = this.m(sFPoint);
        return sFPoint2;
    }

    public final int o(SFPoint sFPoint) {
        SFPoint sFPoint2 = this.n(sFPoint);
        int n2 = this.l(sFPoint2);
        return n2;
    }

    public final void a(evp evp2) {
        assert (this.Initialized);
        assert (evp2 != null);
        this.eof = evp2;
        this.aos().a(this.eof);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.b(this.eof.Color);
        this.d(true);
        if (this.aot()) {
            this.aow();
        }
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        if (this.aot()) {
            this.aow();
        }
    }

    @Override
    protected void C(List list) {
    }

    @Override
    public String toString() {
        return super.toString();
    }

    private void aow() {
        if (this.aot()) {
            this.eog = this.fvt.d(this.eof.axJ, this.bD, ((hbq)this.eof).axO, this.getWidth(), this.eoe);
            this.aos().D(this.fvt.c(this.eog, this.eoe));
        } else {
            this.eog.set(0, this.bD);
            this.aos().D(this.bD);
        }
    }

    private int o(String string, int n2) {
        String string2 = string.substring(0, n2 > string.length() ? string.length() : n2);
        SFSize sFSize = this.fvt.b(this.eof.axJ, string2);
        int n3 = sFSize.W;
        ilv ilv2 = (ilv)this.eof;
        switch (ilv2.axM) {
            case LEFT: {
                break;
            }
            case RIGHT: {
                int n4 = this.fvt.b((dhe)this.eof.axJ, (String)string).W;
                n3 = this.getWidth() - n4 + n3;
                break;
            }
            case CENTER: {
                int n5 = this.fvt.b((dhe)this.eof.axJ, (String)string).W;
                n3 = (this.getWidth() - n5) / 2 + n3;
                break;
            }
            default: {
                assert (false) : ilv2.axM;
                break;
            }
        }
        return n3;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

