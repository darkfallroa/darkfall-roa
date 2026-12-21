// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.List;
import javax.swing.ImageIcon;

public class fnd
extends ggy {
    private List akp = null;
    private final String[] akq = new String[]{"Filename", "Weight(%)", "Weight(%)", "Min Dist.(m)", "Rnd.Rotate (Rad)", "col", "Preview"};

    public fnd() {
    }

    public fnd(List list) {
        this.akp = list;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            case 0: {
                return String.class;
            }
            case 2: {
                return Integer.class;
            }
            case 5: {
                return Color.class;
            }
            case 6: {
                return ImageIcon.class;
            }
        }
        return Float.class;
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        switch (n3) {
            case 1: 
            case 2: {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getRowCount() {
        if (this.akp != null) {
            return this.akp.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.akq.length;
    }

    public void b(cpp cpp2) {
        this.akp.add(cpp2);
        this.fireTableDataChanged();
    }

    public cpp tR(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        cpp cpp2 = (cpp)this.akp.get(n3);
        return cpp2;
    }

    public boolean dl(int n2) {
        cpp cpp2 = this.tR(n2);
        if (cpp2 == null) {
            return false;
        }
        this.akp.remove(cpp2);
        this.fireTableRowsDeleted(n2, n2);
        return true;
    }

    @Override
    public void setValueAt(Object object, int n2, int n3) {
        cpp cpp2 = this.tR(n2);
        if (cpp2 == null) {
            dkh.c(5, "SFObjectScatterTableModel", "setValueAt() No object at row = " + n2);
            return;
        }
        switch (n3) {
            case 1: {
                assert (object instanceof Integer) : "Wrong Type: " + object.getClass().getSimpleName();
                cpp2.me((Integer)object);
                dkh.c(0, this.getClass().getSimpleName(), "setValueAt() weighting % = " + cpp2.aiG());
                break;
            }
            case 2: {
                assert (object instanceof Integer) : "Wrong Type: " + object.getClass().getSimpleName();
                cpp2.me((Integer)object);
                dkh.c(0, this.getClass().getSimpleName(), "setValueAt() weighting % = " + cpp2.aiG());
                this.fireTableDataChanged();
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "SetValue not supported for Type[" + n3 + "] called. Ops?");
                return;
            }
        }
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        cpp cpp2 = this.tR(n2);
        switch (n3) {
            case 0: {
                return cpp2.aiD();
            }
            case 1: {
                return new Float(cpp2.aiG());
            }
            case 2: {
                return new Integer(cpp2.aiG());
            }
            case 3: {
                return new Float(cpp2.aiE());
            }
            case 4: {
                return new Float(cpp2.aiC());
            }
            case 5: {
                return cpp2.aiF();
            }
            case 6: {
                return cpp2.aiJ();
            }
        }
        dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

