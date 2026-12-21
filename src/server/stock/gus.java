// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class gus {
    protected final xr bK = xr.Xf;
    private final eqs KR;
    private final double dzY;
    private final double dzZ;
    private final double dAe;
    private final int hJd;
    private final jwz hJe = new hed(this);
    public final fem hJf = new heb(this);
    private double dAd;

    public gus(eqs eqs2, double d2, double d3, double d4, int n2) {
        assert (d2 <= d4);
        assert (d4 <= d3);
        this.KR = eqs2;
        this.dzY = d2;
        this.dzZ = d3;
        this.dAe = d4;
        this.dAd = d4;
        this.hJd = n2;
        this.oY();
    }

    public final fem bkj() {
        return this.hJf;
    }

    public final jwz lT() {
        return this.hJe;
    }

    public final void bkk() {
        assert (this.KR.fxt.aMd());
        this.hJe.aO(this.dAe);
    }

    private final void oY() {
        Object object;
        String string = "#";
        if (this.hJd > 0) {
            object = new char[this.hJd];
            for (int i2 = 0; i2 < this.hJd; ++i2) {
                object[i2] = 35;
            }
            string = "#." + new String((char[])object);
        }
        object = new DecimalFormat(string);
        String string2 = ((NumberFormat)object).format(this.hJe.bpd());
        this.KR.fxt.iJ(string2);
        this.KR.fxt.id(false);
    }

    static /* synthetic */ eqs a(gus gus2) {
        return gus2.KR;
    }

    static /* synthetic */ double b(gus gus2) {
        return gus2.dAd;
    }

    static /* synthetic */ double c(gus gus2) {
        return gus2.dzY;
    }

    static /* synthetic */ double d(gus gus2) {
        return gus2.dzZ;
    }

    static /* synthetic */ double a(gus gus2, double d2) {
        gus2.dAd = d2;
        return gus2.dAd;
    }

    static /* synthetic */ void e(gus gus2) {
        gus2.oY();
    }

    static /* synthetic */ int f(gus gus2) {
        return gus2.hJd;
    }
}

