// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;

public class nlk
extends nlo {
    private static final DecimalFormat bual = new DecimalFormat("##0.0", nlf.buae);

    public nlk(float f) {
        super(f);
    }

    @Override
    public String fjh() {
        nhi nhi2;
        double d = (double)this.buau / 1.0;
        if (d >= 1000.0) {
            d /= 1000.0;
            nhi2 = nfb.brat;
        } else {
            nhi2 = nfb.bras;
        }
        String string = bual.format(d);
        nlg nlg2 = nhi2.aad(new nly(string));
        return nlg2.fjh();
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nlj) {
            return this.aal((nlj)object);
        }
        return super.equals(object);
    }
}

