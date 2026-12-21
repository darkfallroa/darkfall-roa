// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;
import spenefett.gamelogic.framework.object.SFObject;

class prj
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ prf cbdq;

    public prj(prf prf2) {
        this.cbdq = prf2;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        SFObject sFObject = ((prm)jTable.getModel()).edq(n);
        if (!bl) {
            this.setBackground(Color.white);
        }
        if (sFObject == null) {
            this.setBackground(Color.red);
            this.setText("---INVALID---");
            return this;
        }
        switch (sFObject.getObjectType()) {
            case 41: {
                this.setBackground(new Color(0.7f, 0.7f, 0.7f));
                break;
            }
            case 28: {
                this.setBackground(new Color(0.3f, 1.0f, 0.3f));
            }
        }
        String string = object == null ? "null" : object.toString();
        this.setText(string);
        if (bl) {
            this.setBackground(Color.magenta);
        }
        return this;
    }
}

