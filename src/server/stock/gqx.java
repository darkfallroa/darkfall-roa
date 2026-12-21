// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

class gqx
extends JLabel
implements ListCellRenderer {
    final /* synthetic */ cbt hBs;

    public gqx(cbt cbt2) {
        this.hBs = cbt2;
        this.setOpaque(true);
    }

    public Component getListCellRendererComponent(JList jList, Object object, int n2, boolean bl2, boolean bl3) {
        this.setText(object.toString());
        if (bl2) {
            this.setBackground(cbt.b(this.hBs));
        } else if (cbt.c(this.hBs) != null && n2 >= 0 && cbt.c(this.hBs)[n2]) {
            this.setBackground(cbt.d(this.hBs));
        } else {
            this.setBackground(Color.white);
        }
        return this;
    }
}

