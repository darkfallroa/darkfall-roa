// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.LayoutManager;
import javax.swing.JPanel;

class odw
extends JPanel
implements pwd {
    final /* synthetic */ ocs bwvq;

    public odw(ocs ocs2, LayoutManager layoutManager) {
        this.bwvq = ocs2;
        super(layoutManager);
    }

    @Override
    public void aaa(String string, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropString called with String: " + string);
        lqo lqo2 = new lqo(string);
    }
}

