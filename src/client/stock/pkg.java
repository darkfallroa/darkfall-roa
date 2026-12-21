// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class pkg
extends DefaultTableModel {
    boolean[] bymx;
    final /* synthetic */ pjx cajs;

    pkg(pjx pjx2, Object[][] objectArray, Object[] objectArray2) {
        this.cajs = pjx2;
        super(objectArray, objectArray2);
        this.bymx = new boolean[]{false, false, false};
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        return this.bymx[n2];
    }
}

