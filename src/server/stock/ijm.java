// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;

public class ijm
extends DefaultCellEditor {
    final /* synthetic */ clw cFm;

    public ijm(clw clw2, Vector vector) {
        this.cFm = clw2;
        super(new JComboBox(vector));
    }
}

