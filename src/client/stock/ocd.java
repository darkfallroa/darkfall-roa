// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import javax.swing.DefaultCellEditor;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;

public class ocd
extends JTable {
    private nhv ajf = nhv.sgx();
    private obi bwqx = null;
    private DefaultCellEditor bwqy = new DefaultCellEditor(new JCheckBox());
    private nvt bwdk = null;

    public ocd() {
    }

    public ocd(obi obi2) {
        super(obi2);
        this.bwqx = obi2;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public void afz(List list) {
        this.bwqx.afy(list);
    }

    @Override
    public TableCellEditor getCellEditor(int n, int n2) {
        if (n2 == 0) {
            return this.bwqy;
        }
        return super.getCellEditor(n, n2);
    }

    public TableCellRenderer ths() {
        oce oce2 = new oce(this);
        return oce2;
    }
}

