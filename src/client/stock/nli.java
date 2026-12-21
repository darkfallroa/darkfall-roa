// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;

public class nli
extends nlr {
    private static final DecimalFormat buaj = new DecimalFormat("0 Building Modules", nlf.buae);

    public nli(int n) {
        super(n);
    }

    @Override
    public String fjh() {
        return buaj.format(this.buaz);
    }
}

