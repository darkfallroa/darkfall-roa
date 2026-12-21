// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class jmr
extends AbstractListModel {
    final /* synthetic */ bnn aCG;

    jmr(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public Object getElementAt(int n2) {
        return ((guf)bnn.e((bnn)this.aCG).get((int)n2)).DisplayName;
    }

    @Override
    public int getSize() {
        return bnn.e(this.aCG).size();
    }
}

