// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JInternalFrame;

class bxd
extends JCheckBoxMenuItem {
    private JInternalFrame frame;
    final /* synthetic */ emz ddF;

    public bxd(emz emz2, JInternalFrame jInternalFrame) {
        this.ddF = emz2;
        super(jInternalFrame.getTitle());
        this.frame = jInternalFrame;
    }

    public JInternalFrame Ys() {
        return this.frame;
    }
}

