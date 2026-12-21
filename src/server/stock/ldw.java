// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DropTarget;
import javax.swing.JTable;

public class ldw
extends JTable
implements lkk {
    private hvv kVE = null;

    public ldw() {
    }

    public ldw(hvv hvv2) {
        super(hvv2);
        this.kVE = hvv2;
        fxe fxe2 = new fxe();
        new DropTarget(this, 1, fxe2, true);
    }

    @Override
    public void a(String string, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropString called with String: " + string);
        jtz jtz2 = new jtz(string);
        this.kVE.ad(jtz2);
    }

    public jtz ckD() {
        dkh.c(0, this.getClass().getName(), "Getting selected object!");
        return this.kVE.Bd(this.getSelectedRow());
    }
}

