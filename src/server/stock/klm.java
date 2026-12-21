// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import javax.swing.tree.DefaultMutableTreeNode;

public class klm
extends DefaultMutableTreeNode {
    public static final int SINGLE_SELECTION = 0;
    public static final int kzI = 4;
    protected int selectionMode;
    protected boolean isSelected;
    protected int kzJ = 0;

    public klm() {
        this(null);
    }

    public klm(Object object) {
        this(object, true, false);
    }

    public klm(Object object, boolean bl2, boolean bl3) {
        super(object, bl2);
        this.isSelected = bl3;
        this.setSelectionMode(4);
    }

    public void setSelectionMode(int n2) {
        this.selectionMode = n2;
    }

    public int getSelectionMode() {
        return this.selectionMode;
    }

    public void setSelected(boolean bl2) {
        this.isSelected = bl2;
        if (this.selectionMode == 4 && this.children != null) {
            Enumeration enumeration = this.children.elements();
            while (enumeration.hasMoreElements()) {
                klm klm2 = (klm)enumeration.nextElement();
                klm2.setSelected(bl2);
            }
        }
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    @Override
    public void setUserObject(Object object) {
        if (object instanceof Boolean) {
            this.setSelected((Boolean)object);
        } else {
            super.setUserObject(object);
        }
    }

    public int ccz() {
        return this.kzJ;
    }

    public void Hw(int n2) {
        this.kzJ = n2;
    }
}

