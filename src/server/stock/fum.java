// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;
import javax.swing.JViewport;

public class fum
extends JTable
implements lkk {
    private fnd gUx = null;
    private aoq gUy;

    public fum() {
    }

    public fum(fnd fnd2, aoq aoq2) {
        super(fnd2);
        this.gUx = fnd2;
        this.gUy = aoq2;
        this.setTransferHandler(new cop("[!LogicObject!]"));
        this.setDragEnabled(true);
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        if (this.getParent() instanceof JViewport) {
            JViewport jViewport = (JViewport)this.getParent();
            return jViewport.getHeight() > this.getPreferredSize().height;
        }
        return false;
    }

    public cpp aWD() {
        dkh.c(0, this.getClass().getName(), "Getting selected object!");
        return this.gUx.tR(this.getSelectedRow());
    }

    @Override
    public void a(String string, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropString called with String: " + string);
        jtz jtz2 = new jtz(string);
        this.gUy.v(jtz2);
    }
}

