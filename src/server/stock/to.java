// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

public class to
extends DefaultTableModel {
    public to(Vector vector, Vector vector2) {
        super(vector, vector2);
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        return false;
    }
}

