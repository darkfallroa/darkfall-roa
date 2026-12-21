// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.AbstractTableModel;

class hmm
extends AbstractTableModel {
    final /* synthetic */ jyb ejd;

    hmm(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public int getRowCount() {
        return this.ejd.jUI.size();
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        iqw iqw2 = (iqw)this.ejd.jUI.get(n2);
        if (n3 == 0) {
            return iqw2.jeb;
        }
        if (n3 == 1) {
            return iqw2.jdZ.getResourceName();
        }
        if (n3 == 2) {
            return Integer.valueOf(iqw2.jdZ.eqB).toString() + "-" + iqw2.jdZ.eqC;
        }
        if (n3 == 3) {
            return Float.valueOf(iqw2.jdZ.Probability);
        }
        if (n3 == 4) {
            return iqw2.jea ? "Skin" : "Loot";
        }
        return "blah";
    }
}

