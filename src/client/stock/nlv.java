// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;

public class nlv
extends nlo {
    private static final DecimalFormat bubd = new DecimalFormat("#,##0.00", nlf.buae);

    public nlv(float f) {
        super(f);
    }

    @Override
    public String fjh() {
        return bubd.format(this.buau);
    }
}

