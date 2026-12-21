// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.ListModel;
import javax.swing.event.ListDataListener;

class oss
implements ListModel {
    final /* synthetic */ osn byqb;

    oss(osn osn2) {
        this.byqb = osn2;
    }

    @Override
    public void addListDataListener(ListDataListener listDataListener) {
    }

    public Object getElementAt(int n) {
        return "Point #" + (n + 1);
    }

    @Override
    public int getSize() {
        return this.byqb.bypq.jzc().size();
    }

    @Override
    public void removeListDataListener(ListDataListener listDataListener) {
    }
}

