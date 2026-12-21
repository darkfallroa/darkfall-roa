// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class jmu
extends AbstractListModel {
    final /* synthetic */ bnn aCG;

    jmu(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public Object getElementAt(int n2) {
        Integer[] integerArray = new Integer[bnn.f(this.aCG).size()];
        integerArray = bnn.f(this.aCG).toArray(integerArray);
        return ((guf)bmy.SP().get((Object)integerArray[n2])).DisplayName;
    }

    @Override
    public int getSize() {
        return bnn.f(this.aCG).size();
    }
}

