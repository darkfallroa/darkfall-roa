// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ggd
extends aky {
    public static final djs Out = djs.esX;
    private final String fvr;
    private final int ParameterCount;

    public ggd(String string, int n2) {
        this.fvr = string;
        this.ParameterCount = n2;
    }

    @Override
    public final hbe a(hbe ... hbeArray) {
        if (hbeArray == null) {
            hbeArray = new hbe[]{};
        }
        if (hbeArray.length != this.ParameterCount) {
            // empty if block
        }
        return new eqf(this.fvr, hbeArray);
    }
}

