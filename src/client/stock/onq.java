// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

public class onq
extends DefaultTableModel {
    public onq(Vector vector, Vector vector2) {
        super(vector, vector2);
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        return false;
    }
}

