// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class owo
extends AbstractListModel {
    final /* synthetic */ ovg byxi;

    owo(ovg ovg2) {
        this.byxi = ovg2;
    }

    @Override
    public Object getElementAt(int n) {
        Integer[] integerArray = new Integer[this.byxi.byvv.size()];
        integerArray = this.byxi.byvv.toArray(integerArray);
        return ((dvg)dvm.jtu().get((Object)integerArray[n])).DisplayName;
    }

    @Override
    public int getSize() {
        return this.byxi.byvv.size();
    }
}

