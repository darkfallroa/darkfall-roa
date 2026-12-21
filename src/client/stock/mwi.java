// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

class mwi
extends JLabel
implements ListCellRenderer {
    final /* synthetic */ mwg bnvc;

    public mwi(mwg mwg2) {
        this.bnvc = mwg2;
        this.setOpaque(true);
    }

    public Component getListCellRendererComponent(JList jList, Object object, int n, boolean bl, boolean bl2) {
        this.setText(object.toString());
        if (bl) {
            this.setBackground(this.bnvc.bnuz);
        } else if (this.bnvc.bnuu != null && n >= 0 && this.bnvc.bnuu[n]) {
            this.setBackground(this.bnvc.bnuy);
        } else {
            this.setBackground(Color.white);
        }
        return this;
    }
}

