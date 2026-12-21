// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class jmq
extends AbstractListModel {
    final /* synthetic */ bnn aCG;

    jmq(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public Object getElementAt(int n2) {
        if (bnn.c(this.aCG) == null || n2 < 0 || n2 >= bnn.c(this.aCG).length) {
            return "Material not loaded yet";
        }
        las las2 = (las)bnn.h(this.aCG).get(bnn.c(this.aCG)[n2]);
        if (las2 == null) {
            return "no glob mat at " + n2;
        }
        return n2 + 1 + ":" + las2.DisplayName;
    }

    @Override
    public int getSize() {
        return 8;
    }
}

