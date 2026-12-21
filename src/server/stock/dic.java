// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.ListModel;
import javax.swing.event.ListDataListener;

class dic
implements ListModel {
    final /* synthetic */ apt erX;

    dic(apt apt2) {
        this.erX = apt2;
    }

    @Override
    public void addListDataListener(ListDataListener listDataListener) {
    }

    public Object getElementAt(int n2) {
        String string = (String)krn.g(this.erX.aOg).get(n2);
        if (string.length() >= 15) {
            return string.substring(string.length() - 15, string.length());
        }
        return string;
    }

    @Override
    public int getSize() {
        return krn.g(this.erX.aOg).size();
    }

    @Override
    public void removeListDataListener(ListDataListener listDataListener) {
    }
}

