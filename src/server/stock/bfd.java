// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

public class bfd
extends DefaultTableModel {
    private final String[] con = new String[]{"Name", "Avg", "Median", "Min", "Max", "TexError"};
    final /* synthetic */ gxw cq;

    public bfd(gxw gxw2) {
        this.cq = gxw2;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            case 0: {
                return String.class;
            }
            case 1: {
                return String.class;
            }
            case 2: {
                return String.class;
            }
            case 3: {
                return String.class;
            }
            case 4: {
                return String.class;
            }
        }
        return String.class;
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        switch (n3) {
            default: 
        }
        return false;
    }

    @Override
    public int getRowCount() {
        return gxw.j(this.cq).size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        int n4 = (Integer)gxw.j(this.cq).get(n2);
        ejo ejo2 = (ejo)this.cq.hNb.get(n4);
        if (n3 == 0) {
            String string = ejo2.Filename;
            int n5 = string.lastIndexOf("\\");
            if (n5 != -1) {
                string = string.substring(n5 + 1);
            }
            return string;
        }
        if (ejo2.foK == null) {
            return "*";
        }
        if (n3 == 1) {
            return Float.valueOf(ejo2.foK.fpI);
        }
        if (n3 == 2) {
            return Float.valueOf(ejo2.foK.fpJ);
        }
        if (n3 == 3) {
            return Float.valueOf(ejo2.foK.fpK);
        }
        if (n3 == 4) {
            return Float.valueOf(ejo2.foK.fpL);
        }
        if (n3 == 5) {
            return ejo2.foK.fpO;
        }
        return "*";
    }

    @Override
    public String getColumnName(int n2) {
        return this.con[n2];
    }
}

