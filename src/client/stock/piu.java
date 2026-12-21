// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class piu
extends AbstractListModel {
    String[] bwho = new String[]{"Item 1", "Item 2", "Item 3", "Item 4", "Item 5"};
    final /* synthetic */ pit cagy;

    piu(pit pit2) {
        this.cagy = pit2;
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

