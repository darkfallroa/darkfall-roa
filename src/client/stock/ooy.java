// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DragSource;
import java.awt.dnd.DragSourceListener;
import javax.swing.table.TableModel;

public class ooy
extends nya
implements pvy {
    nhv ajf = nhv.sgx();
    private DragSource bxxc = null;
    private pwh bxxd = null;
    private pvu bxxe = null;
    private nvt bwdk = null;

    public ooy() {
    }

    public ooy(TableModel tableModel) {
        super(tableModel);
        this.bxxc = DragSource.getDefaultDragSource();
        this.bxxd = new pwh();
        this.bxxe = new pvu();
        this.bxxc.createDefaultDragGestureRecognizer(this, 3, this.bxxe);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    @Override
    public DragSourceListener toy() {
        return this.bxxd;
    }

    @Override
    public duz tpa() {
        int n = this.getSelectedRow();
        String string = (String)this.getValueAt(n, 0);
        nhv.aav(0, this.getClass().getName(), "Getting selected object [" + string + "]");
        duw duw2 = new duw();
        duw2.setObjectDescriptionFilename(string);
        return duw2;
    }
}

