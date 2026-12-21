// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;

public class nlu
extends nlo {
    private static final DecimalFormat bubc = new DecimalFormat("0.0", nlf.buae);

    protected nlu() {
    }

    public nlu(float f) {
        super(f);
    }

    @Override
    public String fjh() {
        return bubc.format(this.buau) + "x";
    }
}

