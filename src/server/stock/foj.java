// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class foj
extends DefaultTableModel {
    boolean[] epN;
    final /* synthetic */ cej gjY;

    foj(cej cej2, Object[][] objectArray, Object[] objectArray2) {
        this.gjY = cej2;
        super(objectArray, objectArray2);
        this.epN = new boolean[]{false, false, false};
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        return this.epN[n3];
    }
}

