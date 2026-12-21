// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

class ljj {
    public Set bchk = ner.rzl();

    ljj() {
    }

    public final float qby() {
        float f = 1.0f;
        for (lke lke2 : this.bchk) {
            f *= lke2.cod();
        }
        return f;
    }

    public final float qbz() {
        float f = 0.0f;
        for (lke lke2 : this.bchk) {
            f += lke2.cod();
        }
        return f;
    }
}

