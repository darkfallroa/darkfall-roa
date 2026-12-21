// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

class kxy
extends DefaultTableModel {
    final /* synthetic */ kea dEo;

    kxy(kea kea2, Vector vector, Vector vector2) {
        this.dEo = kea2;
        super(vector, vector2);
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        return false;
    }
}

