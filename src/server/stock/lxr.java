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

public class lxr
extends JPanel
implements TreeCellRenderer {
    protected JCheckBox lAY;
    protected jn lAZ;

    public lxr() {
        this.setLayout(null);
        this.lAY = new JCheckBox();
        this.add(this.lAY);
        this.lAZ = new jn(this);
        this.add(this.lAZ);
        this.lAY.setBackground(UIManager.getColor("Tree.textBackground"));
        this.lAZ.setForeground(UIManager.getColor("Tree.textForeground"));
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        String string = jTree.convertValueToText(object, bl2, bl3, bl4, n2, bl5);
        this.setEnabled(jTree.isEnabled());
        this.lAY.setSelected(((klm)object).isSelected());
        this.lAZ.setFont(jTree.getFont());
        this.lAZ.setText(string);
        this.lAZ.setSelected(bl2);
        this.lAZ.D(bl5);
        if (bl4) {
            this.lAZ.setIcon(UIManager.getIcon("Tree.leafIcon"));
        } else if (bl3) {
            this.lAZ.setIcon(UIManager.getIcon("Tree.openIcon"));
        } else {
            this.lAZ.setIcon(UIManager.getIcon("Tree.closedIcon"));
        }
        return this;
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension dimension = this.lAY.getPreferredSize();
        Dimension dimension2 = this.lAZ.getPreferredSize();
        return new Dimension(dimension.width + dimension2.width, dimension.height < dimension2.height ? dimension2.height : dimension.height);
    }

    @Override
    public void doLayout() {
        Dimension dimension = this.lAY.getPreferredSize();
        Dimension dimension2 = this.lAZ.getPreferredSize();
        int n2 = 0;
        int n3 = 0;
        if (dimension.height < dimension2.height) {
            n2 = (dimension2.height - dimension.height) / 2;
        } else {
            n3 = (dimension.height - dimension2.height) / 2;
        }
        this.lAY.setLocation(0, n2);
        this.lAY.setBounds(0, n2, dimension.width, dimension.height);
        this.lAZ.setLocation(dimension.width, n3);
        this.lAZ.setBounds(dimension.width, n3, dimension2.width, dimension2.height);
    }

    @Override
    public void setBackground(Color color) {
        if (color instanceof ColorUIResource) {
            color = null;
        }
        super.setBackground(color);
    }
}

