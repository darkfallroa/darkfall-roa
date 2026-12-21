// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

public class fbq {
    private Set fUr = kvs.cgA();

    public final void set(int n2) {
        this.fUr.add(n2);
    }

    public int[] aMh() {
        int[] nArray = new int[this.fUr.size()];
        int n2 = 0;
        for (Integer n3 : this.fUr) {
            nArray[n2++] = n3;
        }
        return nArray;
    }

    public final void sq(int n2) {
        this.fUr.remove(n2);
    }

    public final boolean isSet(int n2) {
        return this.fUr.contains(n2);
    }

    public final void clear() {
        this.fUr.clear();
    }
}

