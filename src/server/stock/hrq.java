// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;

public class hrq
extends cxq {
    private static final DecimalFormat ggi = new DecimalFormat("0.0", ayv.brb);

    protected hrq() {
    }

    public hrq(float f2) {
        super(f2);
    }

    @Override
    public String h() {
        return ggi.format(this.ake) + "x";
    }
}

