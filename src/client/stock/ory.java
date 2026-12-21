// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.Vector;
import javax.swing.table.AbstractTableModel;

class ory
extends AbstractTableModel {
    Vector byfv = new Vector();
    final /* synthetic */ orx byoi;

    ory(orx orx2) {
        this.byoi = orx2;
    }

    public int tqx() {
        return this.byfv.size();
    }

    public int eda(int n) {
        return (Integer)this.byfv.get(n);
    }

    public void bwm(String string) {
        String string2 = string.toLowerCase();
        String[] stringArray = string2.split(" ");
        this.byfv.clear();
        for (int i = 0; i < orx.byoc.size(); ++i) {
            String string3 = null;
            string3 = this.byoi.byoh.isSelected() ? ((File)orx.byoc.get(i)).getAbsolutePath().toLowerCase() : ((File)orx.byoc.get(i)).getName().toLowerCase();
            boolean bl = true;
            for (int j = 0; j < stringArray.length; ++j) {
                if (string3.contains(stringArray[j])) continue;
                bl = false;
            }
            if (!bl) continue;
            this.byfv.add(i);
        }
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
    public int getRowCount() {
        return this.byfv.size();
    }

    @Override
    public Object getValueAt(int n, int n2) {
        File file = (File)orx.byoc.get((Integer)this.byfv.get(n));
        if (n2 == 0) {
            return file.getName();
        }
        String string = file.getPath();
        return string.substring(this.byoi.bvks.length(), string.length() - file.getName().length());
    }
}

