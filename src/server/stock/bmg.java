// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Insets;
import java.util.Hashtable;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class bmg
extends JButton
implements TableCellRenderer {
    public static final int NONE = 0;
    public static final int DOWN = 1;
    public static final int UP = 2;
    int cEm = -1;
    Hashtable cEn = new Hashtable();
    JButton cEo;
    JButton cEp;

    public bmg() {
        this.setMargin(new Insets(0, 0, 0, 0));
        this.setHorizontalTextPosition(2);
        this.setIcon(new ayu());
        this.cEo = new JButton();
        this.cEo.setMargin(new Insets(0, 0, 0, 0));
        this.cEo.setHorizontalTextPosition(2);
        this.cEo.setIcon(new elv(1, false, false));
        this.cEo.setPressedIcon(new elv(1, false, true));
        this.cEp = new JButton();
        this.cEp.setMargin(new Insets(0, 0, 0, 0));
        this.cEp.setHorizontalTextPosition(2);
        this.cEp.setIcon(new elv(0, false, false));
        this.cEp.setPressedIcon(new elv(0, false, true));
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        JButton jButton = this;
        Object v2 = this.cEn.get(new Integer(n3));
        if (v2 != null) {
            jButton = (Integer)v2 == 1 ? this.cEo : this.cEp;
        }
        jButton.setText(object == null ? "" : object.toString());
        boolean bl4 = n3 == this.cEm;
        jButton.getModel().setPressed(bl4);
        jButton.getModel().setArmed(bl4);
        return jButton;
    }

    public void iu(int n2) {
        this.cEm = n2;
    }

    public void iv(int n2) {
        if (n2 < 0) {
            return;
        }
        Integer n3 = null;
        Object v2 = this.cEn.get(new Integer(n2));
        n3 = v2 == null ? new Integer(1) : ((Integer)v2 == 1 ? new Integer(2) : new Integer(1));
        this.cEn.clear();
        this.cEn.put(new Integer(n2), n3);
    }

    public int getState(int n2) {
        Object v2 = this.cEn.get(new Integer(n2));
        int n3 = v2 == null ? 0 : ((Integer)v2 == 1 ? 1 : 2);
        return n3;
    }
}

