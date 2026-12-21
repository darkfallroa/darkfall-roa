// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class oze
extends DefaultTableModel {
    Class[] bzfa;
    final /* synthetic */ ozc bzfb;

    oze(ozc ozc2, Object[][] objectArray, Object[] objectArray2) {
        this.bzfb = ozc2;
        super(objectArray, objectArray2);
        this.bzfa = new Class[]{String.class};
    }

    public Class getColumnClass(int n) {
        return this.bzfa[n];
    }
}

