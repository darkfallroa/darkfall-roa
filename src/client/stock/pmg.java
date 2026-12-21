// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class pmg
extends DefaultTreeCellRenderer {
    private Color caps = new Color(128, 0, 64);
    private Color capt = new Color(65, 110, 245);
    private Color capu = new Color(0, 128, 128);
    private Color capv = Color.black;
    private Color capw = Color.black;
    private Font capx = new Font("Helvetica", 1, 14);
    final /* synthetic */ plv capy;

    public pmg(plv plv2) {
        this.capy = plv2;
        this.setFont(this.capx);
        this.setLeafIcon(null);
        this.setClosedIcon(null);
        this.setOpenIcon(null);
        this.setBackgroundSelectionColor(Color.lightGray);
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        int n2 = ((acy)object).aca();
        if (n2 == 1) {
            if (bl) {
                this.setTextSelectionColor(this.caps);
            } else {
                this.setTextNonSelectionColor(this.caps);
            }
        } else if (n2 == 2) {
            if (bl) {
                this.setTextSelectionColor(this.capt);
            } else {
                this.setTextNonSelectionColor(this.capt);
            }
        } else if (n2 == 3) {
            if (bl) {
                this.setTextSelectionColor(this.capu);
            } else {
                this.setTextNonSelectionColor(this.capu);
            }
        } else if (bl) {
            this.setTextSelectionColor(this.capw);
        } else {
            this.setTextNonSelectionColor(this.capw);
        }
        return super.getTreeCellRendererComponent(jTree, object, bl, bl2, bl3, n, bl4);
    }
}

