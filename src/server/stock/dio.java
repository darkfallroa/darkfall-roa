// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

class dio
implements ListCellRenderer {
    final /* synthetic */ apt erX;

    dio(apt apt2) {
        this.erX = apt2;
    }

    public Component getListCellRendererComponent(JList jList, Object object, int n2, boolean bl2, boolean bl3) {
        String string = (String)object;
        JButton jButton = (JButton)this.erX.aOe.get(string);
        if (jButton == null) {
            jButton = new JButton(string);
            this.erX.aOe.put(string, jButton);
        }
        if (bl2) {
            jButton.setBackground(Color.RED);
        } else {
            jButton.setBackground(Color.GRAY);
        }
        return jButton;
    }
}

