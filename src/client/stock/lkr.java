// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

public class lkr {
    private Set bcfh = ner.rzl();

    public final void dka(int n) {
        this.bcfh.add(n);
    }

    public int[] qfh() {
        int[] nArray = new int[this.bcfh.size()];
        int n = 0;
        for (Integer n2 : this.bcfh) {
            nArray[n++] = n2;
        }
        return nArray;
    }

    public final void dkb(int n) {
        this.bcfh.remove(n);
    }

    public final boolean dkc(int n) {
        return this.bcfh.contains(n);
    }

    public final void qfi() {
        this.bcfh.clear();
    }
}

