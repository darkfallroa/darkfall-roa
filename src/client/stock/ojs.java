// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.List;
import javax.swing.ImageIcon;

public class ojs
extends olb {
    private List ahy = null;
    private final String[] bxir = new String[]{"Filename", "Weight(%)", "Weight(%)", "Min Dist.(m)", "Rnd.Rotate (Rad)", "col", "Preview"};

    public ojs() {
    }

    public ojs(List list) {
        this.ahy = list;
    }

    public Class getColumnClass(int n) {
        switch (n) {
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
    public boolean isCellEditable(int n, int n2) {
        switch (n2) {
            case 1: 
            case 2: {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getRowCount() {
        if (this.ahy != null) {
            return this.ahy.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.bxir.length;
    }

    public void aab(oju oju2) {
        this.ahy.add(oju2);
        this.fireTableDataChanged();
    }

    public oju ecn(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        oju oju2 = (oju)this.ahy.get(n2);
        return oju2;
    }

    public boolean ecd(int n) {
        oju oju2 = this.ecn(n);
        if (oju2 == null) {
            return false;
        }
        this.ahy.remove(oju2);
        this.fireTableRowsDeleted(n, n);
        return true;
    }

    @Override
    public void setValueAt(Object object, int n, int n2) {
        oju oju2 = this.ecn(n);
        if (oju2 == null) {
            nhv.aav(5, "SFObjectScatterTableModel", "setValueAt() No object at row = " + n);
            return;
        }
        switch (n2) {
            case 1: {
                assert (object instanceof Integer) : "Wrong Type: " + object.getClass().getSimpleName();
                oju2.ecp((Integer)object);
                nhv.aav(0, this.getClass().getSimpleName(), "setValueAt() weighting % = " + oju2.tma());
                break;
            }
            case 2: {
                assert (object instanceof Integer) : "Wrong Type: " + object.getClass().getSimpleName();
                oju2.ecp((Integer)object);
                nhv.aav(0, this.getClass().getSimpleName(), "setValueAt() weighting % = " + oju2.tma());
                this.fireTableDataChanged();
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "SetValue not supported for Type[" + n2 + "] called. Ops?");
                return;
            }
        }
    }

    @Override
    public Object getValueAt(int n, int n2) {
        oju oju2 = this.ecn(n);
        switch (n2) {
            case 0: {
                return oju2.tlx();
            }
            case 1: {
                return new Float(oju2.tma());
            }
            case 2: {
                return new Integer(oju2.tma());
            }
            case 3: {
                return new Float(oju2.tly());
            }
            case 4: {
                return new Float(oju2.tlw());
            }
            case 5: {
                return oju2.tlz();
            }
            case 6: {
                return oju2.tmc();
            }
        }
        nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n) {
        return this.bxir[n];
    }
}

