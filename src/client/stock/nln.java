// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class nln
extends nmc {
    private static final DecimalFormatSymbols buaq = new DecimalFormatSymbols();
    private static final DecimalFormat buar = new DecimalFormat("+#0.00", buaq);
    public final float buas;

    public nln(String string, float f) {
        super(string);
        assert (string != null);
        this.buas = f;
    }

    @Override
    public String fjh() {
        return super.fjh() + " " + buar.format(this.buas);
    }

    public final boolean aaa(nln nln2) {
        return super.aaa(nln2) && nfu.abs(this.buas, nln2.buas);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nln) {
            return this.aaa((nln)object);
        }
        return super.equals(object);
    }

    public final int aab(nln nln2) {
        int n = super.aak(nln2);
        if (n == 0) {
            n = (int)Math.signum(this.buas - nln2.buas);
        }
        return n;
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nln) {
            return this.aab((nln)nlg2);
        }
        return this.fjh().compareTo(nlg2.fjh());
    }
}

