// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;

public class gbt
extends ksv {
    private static final DecimalFormat ggi = new DecimalFormat("0 Building Modules", ayv.brb);

    public gbt(int n2) {
        super(n2);
    }

    @Override
    public String h() {
        return ggi.format(this.Value);
    }
}

