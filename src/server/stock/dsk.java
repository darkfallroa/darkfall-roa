// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

final class dsk
implements Comparator {
    dsk() {
    }

    public int a(jir jir2, jir jir3) {
        float f2 = jir3.jBt - jir2.jBt;
        if (f2 < 0.0f) {
            return -1;
        }
        if (f2 > 0.0f) {
            return 1;
        }
        return 0;
    }
}

