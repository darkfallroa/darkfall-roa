// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.Vector;
import javax.swing.table.AbstractTableModel;

class xm
extends AbstractTableModel {
    private Vector WN = new Vector();
    final /* synthetic */ lsg WO;

    private xm(lsg lsg2) {
        this.WO = lsg2;
    }

    public int pl() {
        return this.WN.size();
    }

    public int cv(int n2) {
        return (Integer)this.WN.get(n2);
    }

    public void bq(String string) {
        String string2 = string.toLowerCase();
        String[] stringArray = string2.split(" ");
        this.WN.clear();
        for (int i2 = 0; i2 < lsg.cqF().size(); ++i2) {
            String string3 = null;
            string3 = lsg.a(this.WO).isSelected() ? ((File)lsg.cqF().get(i2)).getAbsolutePath().toLowerCase() : ((File)lsg.cqF().get(i2)).getName().toLowerCase();
            boolean bl2 = true;
            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                if (string3.contains(stringArray[i3])) continue;
                bl2 = false;
            }
            if (!bl2) continue;
            this.WN.add(i2);
        }
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
    public int getRowCount() {
        return this.WN.size();
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        File file = (File)lsg.cqF().get((Integer)this.WN.get(n2));
        if (n3 == 0) {
            return file.getName();
        }
        String string = file.getPath();
        return string.substring(lsg.b(this.WO).length(), string.length() - file.getName().length());
    }

    /* synthetic */ xm(lsg lsg2, auj auj2) {
        this(lsg2);
    }

    static /* synthetic */ Vector a(xm xm2) {
        return xm2.WN;
    }
}

