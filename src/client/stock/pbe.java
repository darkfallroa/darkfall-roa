// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.AbstractTableModel;

class pbe
extends AbstractTableModel {
    final /* synthetic */ ozk bzit;

    pbe(ozk ozk2) {
        this.bzit = ozk2;
    }

    @Override
    public int getColumnCount() {
        return 1;
    }

    @Override
    public int getRowCount() {
        return this.bzit.bzfn.size();
    }

    @Override
    public Object getValueAt(int n, int n2) {
        return this.bzit.bwwm[(Integer)this.bzit.bzfn.get(n)].getName();
    }
}

