// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JCheckBox;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import javax.swing.UIManager;

class dvz
extends JCheckBox
implements ListCellRenderer {
    final /* synthetic */ con eIe;

    public dvz(con con2) {
        this.eIe = con2;
        this.setBackground(UIManager.getColor("List.textBackground"));
        this.setForeground(UIManager.getColor("List.textForeground"));
    }

    public Component getListCellRendererComponent(JList jList, Object object, int n2, boolean bl2, boolean bl3) {
        this.setEnabled(jList.isEnabled());
        this.setSelected(((esx)object).isSelected());
        this.setFont(jList.getFont());
        this.setText(object.toString());
        return this;
    }
}

