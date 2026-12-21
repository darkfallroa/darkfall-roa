// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;
import javax.swing.JViewport;

public class ojq
extends JTable
implements pwd {
    private ojs bxip = null;
    private oka bxiq;

    public ojq() {
    }

    public ojq(ojs ojs2, oka oka2) {
        super(ojs2);
        this.bxip = ojs2;
        this.bxiq = oka2;
        this.setTransferHandler(new pwm("[!LogicObject!]"));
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

    public oju tlo() {
        nhv.aav(0, this.getClass().getName(), "Getting selected object!");
        return this.bxip.ecn(this.getSelectedRow());
    }

    @Override
    public void aaa(String string, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropString called with String: " + string);
        lqo lqo2 = new lqo(string);
        this.bxiq.abq(lqo2);
    }
}

