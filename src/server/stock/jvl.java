// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class jvl
extends DefaultTableModel {
    Class[] epM;
    boolean[] epN;
    final /* synthetic */ clw cFm;

    jvl(clw clw2, Object[][] objectArray, Object[] objectArray2) {
        this.cFm = clw2;
        super(objectArray, objectArray2);
        this.epM = new Class[]{Object.class, Integer.class, Integer.class};
        this.epN = new boolean[]{false, true, true};
    }

    public Class getColumnClass(int n2) {
        return this.epM[n2];
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        return this.epN[n3];
    }
}

