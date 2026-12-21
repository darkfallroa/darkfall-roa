// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.AbstractTableModel;

class evn
extends AbstractTableModel {
    final /* synthetic */ jah dB;

    private evn(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public int getColumnCount() {
        return 1;
    }

    @Override
    public int getRowCount() {
        return jah.a(this.dB).size();
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        return jah.b(this.dB)[(Integer)jah.a(this.dB).get(n2)].getName();
    }

    /* synthetic */ evn(jah jah2, ibp ibp2) {
        this(jah2);
    }
}

