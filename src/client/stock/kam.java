// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class kam {
    protected final hhq axem = hhq.akxy;
    final kxb axen;
    private final double axeo;
    final int axep;
    private final kac axeq = new kan(this);
    public final kyl axer = new kao(this);
    double axes;
    double axet;
    double axeu;

    public kam(kxb kxb2, double d, double d2, double d3, int n) {
        assert (d <= d3);
        assert (d3 <= d2);
        this.axen = kxb2;
        this.axet = d;
        this.axeu = d2;
        this.axeo = d3;
        this.axes = d3;
        this.axep = n;
        this.oul();
    }

    public final kyl oui() {
        return this.axer;
    }

    public final kac ouj() {
        return this.axeq;
    }

    public final void ouk() {
        assert (this.axen.barz.mvr());
        this.axeq.ahg(this.axeo);
    }

    final void oul() {
        Object object;
        Object object2 = "#";
        if (this.axep > 0) {
            object = new char[this.axep];
            for (int i = 0; i < this.axep; ++i) {
                object[i] = 35;
            }
            object2 = "#." + new String((char[])object);
        }
        object = new DecimalFormat((String)object2);
        String string = ((NumberFormat)object).format(this.axeq.oub());
        this.axen.barz.bao(string);
        this.axen.barz.bbx(false);
    }
}

