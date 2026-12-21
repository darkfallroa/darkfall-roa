// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Set;

final class pyy {
    final List ccae;
    final Set ccaf;
    final float ccag;
    final int ccah;
    final int ccai;
    final float ccaj;
    float mlj = 0.0f;
    int nmn;
    List ccak;

    pyy(List list, float f, int n, int n2, float f2) {
        this.ccae = list;
        this.ccaf = ner.rzl();
        if (list != null) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                int[] nArray;
                for (int n3 : nArray = (int[])iterator.next()) {
                    this.ccaf.add(n3);
                }
            }
        }
        this.ccag = f;
        this.ccah = n;
        this.ccai = n2;
        this.ccaj = f2;
        this.nmn = 0;
    }
}

