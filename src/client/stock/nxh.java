// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

class nxh
implements ListCellRenderer {
    final /* synthetic */ nxb bwer;

    nxh(nxb nxb2) {
        this.bwer = nxb2;
    }

    public Component getListCellRendererComponent(JList jList, Object object, int n, boolean bl, boolean bl2) {
        String string = (String)object;
        JButton jButton = (JButton)this.bwer.bweh.get(string);
        if (jButton == null) {
            jButton = new JButton(string);
            this.bwer.bweh.put(string, jButton);
        }
        if (bl) {
            jButton.setBackground(Color.RED);
        } else {
            jButton.setBackground(Color.GRAY);
        }
        return jButton;
    }
}

