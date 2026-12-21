// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

class per
extends DefaultTableModel {
    final /* synthetic */ ped bzup;

    per(ped ped2, Vector vector, Vector vector2) {
        this.bzup = ped2;
        super(vector, vector2);
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        return false;
    }
}

