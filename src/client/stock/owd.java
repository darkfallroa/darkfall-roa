// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class owd
extends AbstractListModel {
    String[] bwho = new String[]{"Item 1", "Item 2", "Item 3", "Item 4", "Item 5"};
    final /* synthetic */ ovg byww;

    owd(ovg ovg2) {
        this.byww = ovg2;
    }

    @Override
    public int getSize() {
        return this.bwho.length;
    }

    @Override
    public Object getElementAt(int n) {
        return this.bwho[n];
    }
}

