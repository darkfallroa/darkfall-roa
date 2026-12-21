// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class nme
extends nlo {
    private static final DecimalFormat bubr = new DecimalFormat("0.00", nlf.buae);

    public nme(float f) {
        super(f);
        bubr.setRoundingMode(RoundingMode.DOWN);
    }

    @Override
    public String fjh() {
        return bubr.format(this.buau);
    }
}

