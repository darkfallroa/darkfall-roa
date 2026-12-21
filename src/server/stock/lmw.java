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

public class lmw
extends JTable {
    private dkh Ua = dkh.aqz();
    private ica loj = null;
    private DefaultCellEditor lok = new DefaultCellEditor(new JCheckBox());
    private frh fx = null;

    public lmw() {
    }

    public lmw(ica ica2) {
        super(ica2);
        this.loj = ica2;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public void V(List list) {
        this.loj.aq(list);
    }

    @Override
    public TableCellEditor getCellEditor(int n2, int n3) {
        if (n3 == 0) {
            return this.lok;
        }
        return super.getCellEditor(n2, n3);
    }

    public TableCellRenderer cnE() {
        hbr hbr2 = new hbr(this);
        return hbr2;
    }
}

