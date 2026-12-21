// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntSupplier;

public final class rpg {
    public static final IntSupplier cpko = new rph();

    private rpg() {
    }

    public static boolean ape(int n, int n2) {
        return n > 0 && n2 < n;
    }

    public static boolean aaa(int n, IntSupplier intSupplier) {
        return n > 0 && rpg.ape(n, intSupplier.getAsInt());
    }

    public static int aaa(int n, int n2, IntSupplier intSupplier) {
        if (n <= 0 || n2 <= 0) {
            return 0;
        }
        int n3 = 0;
        for (int i = 0; i < n; ++i) {
            if (!rpg.ape(n2, intSupplier.getAsInt())) continue;
            ++n3;
        }
        return n3;
    }
}

