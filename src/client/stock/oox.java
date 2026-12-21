// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DragSource;
import java.awt.dnd.DragSourceListener;
import javax.swing.table.TableModel;

public class oox
extends nya
implements pvw {
    private DragSource bxxc = null;
    private pwh bxxd = null;
    private pvu bxxe = null;

    public oox() {
    }

    public oox(TableModel tableModel) {
        super(tableModel);
        this.bxxc = DragSource.getDefaultDragSource();
        this.bxxd = new pwh();
        this.bxxe = new pvu();
        this.bxxc.createDefaultDragGestureRecognizer(this, 3, this.bxxe);
    }

    @Override
    public DragSourceListener toy() {
        return this.bxxd;
    }

    @Override
    public cgf toz() {
        System.out.println("SFJTable: Getting selected object!");
        int n = this.getSelectedRow();
        String string = (String)this.getValueAt(n, 0);
        System.out.println("SFJTable: Getting selected object [" + string + "] !");
        return null;
    }
}

