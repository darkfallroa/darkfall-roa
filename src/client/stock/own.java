// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class own
extends AbstractListModel {
    final /* synthetic */ ovg byxh;

    own(ovg ovg2) {
        this.byxh = ovg2;
    }

    @Override
    public Object getElementAt(int n) {
        return ((dvg)this.byxh.byvw.get((int)n)).DisplayName;
    }

    @Override
    public int getSize() {
        return this.byxh.byvw.size();
    }
}

