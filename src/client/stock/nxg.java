// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.ListModel;
import javax.swing.event.ListDataListener;

class nxg
implements ListModel {
    final /* synthetic */ nxb bweq;

    nxg(nxb nxb2) {
        this.bweq = nxb2;
    }

    @Override
    public void addListDataListener(ListDataListener listDataListener) {
    }

    public Object getElementAt(int n) {
        String string = (String)this.bweq.bwej.bwbl.get(n);
        if (string.length() >= 15) {
            return string.substring(string.length() - 15, string.length());
        }
        return string;
    }

    @Override
    public int getSize() {
        return this.bweq.bwej.bwbl.size();
    }

    @Override
    public void removeListDataListener(ListDataListener listDataListener) {
    }
}

