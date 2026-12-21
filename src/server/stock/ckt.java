// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DragSource;
import java.awt.dnd.DragSourceListener;
import javax.swing.table.TableModel;

public class ckt
extends kws
implements bre {
    dkh Ua = dkh.aqz();
    private DragSource dHR = null;
    private jfc dHS = null;
    private cmw dHT = null;
    private frh fx = null;

    public ckt() {
    }

    public ckt(TableModel tableModel) {
        super(tableModel);
        this.dHR = DragSource.getDefaultDragSource();
        this.dHS = new jfc();
        this.dHT = new cmw();
        this.dHR.createDefaultDragGestureRecognizer(this, 3, this.dHT);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    @Override
    public DragSourceListener Vw() {
        return this.dHS;
    }

    @Override
    public lzg Vv() {
        int n2 = this.getSelectedRow();
        String string = (String)this.getValueAt(n2, 0);
        dkh.c(0, this.getClass().getName(), "Getting selected object [" + string + "]");
        izh izh2 = new izh();
        izh2.setObjectDescriptionFilename(string);
        return izh2;
    }
}

