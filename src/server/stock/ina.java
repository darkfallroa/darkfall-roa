// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DragSource;
import java.awt.dnd.DragSourceListener;
import javax.swing.table.TableModel;

public class ina
extends kws
implements elw {
    private DragSource dHR = null;
    private jfc dHS = null;
    private cmw dHT = null;

    public ina() {
    }

    public ina(TableModel tableModel) {
        super(tableModel);
        this.dHR = DragSource.getDefaultDragSource();
        this.dHS = new jfc();
        this.dHT = new cmw();
        this.dHR.createDefaultDragGestureRecognizer(this, 3, this.dHT);
    }

    @Override
    public DragSourceListener Vw() {
        return this.dHS;
    }

    @Override
    public esw aEt() {
        System.out.println("SFJTable: Getting selected object!");
        int n2 = this.getSelectedRow();
        String string = (String)this.getValueAt(n2, 0);
        System.out.println("SFJTable: Getting selected object [" + string + "] !");
        return null;
    }
}

