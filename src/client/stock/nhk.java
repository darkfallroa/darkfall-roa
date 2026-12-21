// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nhk
extends nhj {
    private final String[] btig;
    private final int btih;

    public nhk(String[] stringArray, int n) {
        for (int i = 0; i < stringArray.length; ++i) {
            assert (stringArray[i] != null);
        }
        this.btig = stringArray;
        this.btih = n;
    }

    @Override
    public final nhi dxm(int n) {
        if (n < 0 || n >= this.btig.length) {
            n %= this.btig.length;
        }
        return new nhl(this.btig[n], this.btih);
    }

    @Override
    public final int agv() {
        return this.btig.length;
    }
}

