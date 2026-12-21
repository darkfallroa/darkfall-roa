// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.ListModel;
import javax.swing.event.ListDataListener;

class axt
implements ListModel {
    final /* synthetic */ iav bok;

    axt(iav iav2) {
        this.bok = iav2;
    }

    @Override
    public void addListDataListener(ListDataListener listDataListener) {
    }

    public Object getElementAt(int n2) {
        return "Point #" + (n2 + 1);
    }

    @Override
    public int getSize() {
        return iav.c(this.bok).cjg().size();
    }

    @Override
    public void removeListDataListener(ListDataListener listDataListener) {
    }
}

