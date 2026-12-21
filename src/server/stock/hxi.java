// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;

public class hxi
extends DefaultCellEditor {
    public hxi(String[] stringArray) {
        super(new JComboBox<String>(stringArray));
    }
}

