// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class nlq
extends nmc {
    private static final DecimalFormatSymbols buav = new DecimalFormatSymbols();
    private static final DecimalFormat buaw = new DecimalFormat("+#0.00", buav);
    private final float buax;
    private final String buay;
    private final boolean cgty;

    public nlq(String string, String string2) {
        this(string, string2, -1.0f);
    }

    public nlq(String string, String string2, float f) {
        this(string, string2, f, true);
    }

    public nlq(String string, String string2, float f, boolean bl) {
        super(string);
        this.buay = string2;
        this.buax = f;
        this.cgty = bl;
    }

    @Override
    public String fjh() {
        if (this.buax < 0.0f) {
            return "Transmutation (" + this.buay + "): " + super.fjh();
        }
        if (this.cgty) {
            return super.fjh() + " (" + this.buay + ") " + buaw.format(this.buax);
        }
        return super.fjh() + " " + buaw.format(this.buax);
    }
}

