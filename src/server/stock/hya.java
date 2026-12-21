// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class hya
extends cxq {
    private static final DecimalFormat ggi = new DecimalFormat("0.0 kg", ayv.brb);

    public hya(float f2) {
        super(f2);
        ggi.setRoundingMode(RoundingMode.DOWN);
    }

    @Override
    public String h() {
        return ggi.format(this.ake);
    }
}

