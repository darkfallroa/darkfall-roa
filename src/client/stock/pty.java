// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;

public class pty
extends DefaultCellEditor {
    final /* synthetic */ psb cbne;

    public pty(psb psb2, Vector vector) {
        this.cbne = psb2;
        super(new JComboBox(vector));
    }
}

