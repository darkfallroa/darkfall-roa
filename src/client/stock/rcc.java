// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class rcc {
    public final String[] clgh;
    public final int[] clhk;
    public final int[] btpr;

    rcc(List list, List list2, List list3) {
        this.clgh = list.toArray(new String[0]);
        this.clhk = new int[list2.size()];
        this.btpr = new int[list3.size()];
        for (int i = 0; i < this.clhk.length; ++i) {
            this.clhk[i] = (Integer)list2.get(i);
            this.btpr[i] = (Integer)list3.get(i);
        }
    }
}

