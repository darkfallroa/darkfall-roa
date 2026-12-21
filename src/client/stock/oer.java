// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class oer
extends AbstractListModel {
    final /* synthetic */ oen bwyt;

    oer(oen oen2) {
        this.bwyt = oen2;
    }

    @Override
    public Object getElementAt(int n) {
        return this.bwyt.bwyh.get(n);
    }

    @Override
    public int getSize() {
        return this.bwyt.bwyh.size();
    }
}

