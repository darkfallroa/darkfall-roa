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

public class ola
extends JButton
implements TableCellRenderer {
    public static final int bxml = 0;
    public static final int bxmm = 1;
    public static final int bxmn = 2;
    int bxmo = -1;
    Hashtable bxmp = new Hashtable();
    JButton bxmq;
    JButton bxmr;

    public ola() {
        this.setMargin(new Insets(0, 0, 0, 0));
        this.setHorizontalTextPosition(2);
        this.setIcon(new oky());
        this.bxmq = new JButton();
        this.bxmq.setMargin(new Insets(0, 0, 0, 0));
        this.bxmq.setHorizontalTextPosition(2);
        this.bxmq.setIcon(new okx(1, false, false));
        this.bxmq.setPressedIcon(new okx(1, false, true));
        this.bxmr = new JButton();
        this.bxmr.setMargin(new Insets(0, 0, 0, 0));
        this.bxmr.setHorizontalTextPosition(2);
        this.bxmr.setIcon(new okx(0, false, false));
        this.bxmr.setPressedIcon(new okx(0, false, true));
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        JButton jButton = this;
        Object v = this.bxmp.get(new Integer(n2));
        if (v != null) {
            jButton = (Integer)v == 1 ? this.bxmq : this.bxmr;
        }
        jButton.setText(object == null ? "" : object.toString());
        boolean bl3 = n2 == this.bxmo;
        jButton.getModel().setPressed(bl3);
        jButton.getModel().setArmed(bl3);
        return jButton;
    }

    public void ecq(int n) {
        this.bxmo = n;
    }

    public void ecr(int n) {
        if (n < 0) {
            return;
        }
        Integer n2 = null;
        Object v = this.bxmp.get(new Integer(n));
        n2 = v == null ? new Integer(1) : ((Integer)v == 1 ? new Integer(2) : new Integer(1));
        this.bxmp.clear();
        this.bxmp.put(new Integer(n), n2);
    }

    public int ecs(int n) {
        Object v = this.bxmp.get(new Integer(n));
        int n2 = v == null ? 0 : ((Integer)v == 1 ? 1 : 2);
        return n2;
    }
}

