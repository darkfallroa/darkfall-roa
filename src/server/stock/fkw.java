// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;

public class fkw
extends cxq {
    private static final DecimalFormat ggi = new DecimalFormat("##0.0", ayv.brb);

    public fkw(float f2) {
        super(f2);
    }

    @Override
    public String h() {
        aky aky2;
        double d2 = (double)this.ake / 1.0;
        if (d2 >= 1000.0) {
            d2 /= 1000.0;
            aky2 = eab.eWO;
        } else {
            aky2 = eab.eWN;
        }
        String string = ggi.format(d2);
        hbe hbe2 = aky2.a(new lns(string));
        return hbe2.h();
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof cya) {
            return this.k((cya)object);
        }
        return super.equals(object);
    }
}

