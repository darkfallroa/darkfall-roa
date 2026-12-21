// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.AbstractTableModel;

class oah
extends AbstractTableModel {
    final /* synthetic */ oac bwmp;

    oah(oac oac2) {
        this.bwmp = oac2;
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public int getRowCount() {
        return this.bwmp.bwlf.size();
    }

    @Override
    public Object getValueAt(int n, int n2) {
        oav oav2 = (oav)this.bwmp.bwlf.get(n);
        if (n2 == 0) {
            return oav2.bwne;
        }
        if (n2 == 1) {
            return oav2.bwnc.getResourceName();
        }
        if (n2 == 2) {
            return Integer.valueOf(oav2.bwnc.ngo).toString() + "-" + oav2.bwnc.ngp;
        }
        if (n2 == 3) {
            return Float.valueOf(oav2.bwnc.Probability);
        }
        if (n2 == 4) {
            return oav2.bwnd ? "Skin" : "Loot";
        }
        return "blah";
    }
}

