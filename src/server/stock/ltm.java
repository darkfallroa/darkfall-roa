// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ltm
extends bfs {
    private final String[] ltW;
    private final int ParameterCount;

    public ltm(String[] stringArray, int n2) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            assert (stringArray[i2] != null);
        }
        this.ltW = stringArray;
        this.ParameterCount = n2;
    }

    @Override
    public final aky hs(int n2) {
        if (n2 < 0 || n2 >= this.ltW.length) {
            n2 %= this.ltW.length;
        }
        return new ggd(this.ltW[n2], this.ParameterCount);
    }

    @Override
    public final int getSelectionCount() {
        return this.ltW.length;
    }
}

