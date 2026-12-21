// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

public class opz
extends DefaultTableModel {
    private final String[] bygc = new String[]{"Name", "Avg", "Median", "Min", "Max", "TexError"};
    final /* synthetic */ ops bygd;

    public opz(ops ops2) {
        this.bygd = ops2;
    }

    public Class getColumnClass(int n) {
        switch (n) {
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
    public boolean isCellEditable(int n, int n2) {
        switch (n2) {
            default: 
        }
        return false;
    }

    @Override
    public int getRowCount() {
        return this.bygd.byfv.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        int n3 = (Integer)this.bygd.byfv.get(n);
        opr opr2 = (opr)this.bygd.byfn.get(n3);
        if (n2 == 0) {
            String string = opr2.Filename;
            int n4 = string.lastIndexOf("\\");
            if (n4 != -1) {
                string = string.substring(n4 + 1);
            }
            return string;
        }
        if (opr2.byff == null) {
            return "*";
        }
        if (n2 == 1) {
            return Float.valueOf(opr2.byff.bmxs);
        }
        if (n2 == 2) {
            return Float.valueOf(opr2.byff.bmxt);
        }
        if (n2 == 3) {
            return Float.valueOf(opr2.byff.bmxu);
        }
        if (n2 == 4) {
            return Float.valueOf(opr2.byff.bmxv);
        }
        if (n2 == 5) {
            return opr2.byff.bmxy;
        }
        return "*";
    }

    @Override
    public String getColumnName(int n) {
        return this.bygc[n];
    }
}

