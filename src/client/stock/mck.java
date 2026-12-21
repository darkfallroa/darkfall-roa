// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class mck
extends mbb {
    private List Resources = ner.rzj();
    private njd[] bjdf;

    public void aaa(String string, String[] stringArray, int[] nArray) {
        njd njd2 = new njd();
        njd2.ResourceName = string;
        njd2.btpq = stringArray;
        njd2.btpr = nArray;
        this.Resources.add(njd2);
    }

    public void qsn() {
        this.bjdf = this.Resources.toArray(new njd[this.Resources.size()]);
    }

    public njd[] qso() {
        return this.bjdf;
    }
}

