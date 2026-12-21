// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JTree;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import javax.swing.tree.TreeCellRenderer;

public class ole
extends JPanel
implements TreeCellRenderer {
    protected JCheckBox bxnb;
    protected olf bxnc;

    public ole() {
        this.setLayout(null);
        this.bxnb = new JCheckBox();
        this.add(this.bxnb);
        this.bxnc = new olf(this);
        this.add(this.bxnc);
        this.bxnb.setBackground(UIManager.getColor("Tree.textBackground"));
        this.bxnc.setForeground(UIManager.getColor("Tree.textForeground"));
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        String string = jTree.convertValueToText(object, bl, bl2, bl3, n, bl4);
        this.setEnabled(jTree.isEnabled());
        this.bxnb.setSelected(((old)object).ahe());
        this.bxnc.setFont(jTree.getFont());
        this.bxnc.setText(string);
        this.bxnc.aap(bl);
        this.bxnc.bbo(bl4);
        if (bl3) {
            this.bxnc.setIcon(UIManager.getIcon("Tree.leafIcon"));
        } else if (bl2) {
            this.bxnc.setIcon(UIManager.getIcon("Tree.openIcon"));
        } else {
            this.bxnc.setIcon(UIManager.getIcon("Tree.closedIcon"));
        }
        return this;
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension dimension = this.bxnb.getPreferredSize();
        Dimension dimension2 = this.bxnc.getPreferredSize();
        return new Dimension(dimension.width + dimension2.width, dimension.height < dimension2.height ? dimension2.height : dimension.height);
    }

    @Override
    public void doLayout() {
        Dimension dimension = this.bxnb.getPreferredSize();
        Dimension dimension2 = this.bxnc.getPreferredSize();
        int n = 0;
        int n2 = 0;
        if (dimension.height < dimension2.height) {
            n = (dimension2.height - dimension.height) / 2;
        } else {
            n2 = (dimension.height - dimension2.height) / 2;
        }
        this.bxnb.setLocation(0, n);
        this.bxnb.setBounds(0, n, dimension.width, dimension.height);
        this.bxnc.setLocation(dimension.width, n2);
        this.bxnc.setBounds(dimension.width, n2, dimension2.width, dimension2.height);
    }

    @Override
    public void setBackground(Color color) {
        if (color instanceof ColorUIResource) {
            color = null;
        }
        super.setBackground(color);
    }
}

