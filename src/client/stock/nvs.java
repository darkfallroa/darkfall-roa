// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JInternalFrame;

class nvs
extends JCheckBoxMenuItem {
    private JInternalFrame bvzy;
    final /* synthetic */ nvl bvzz;

    public nvs(nvl nvl2, JInternalFrame jInternalFrame) {
        this.bvzz = nvl2;
        super(jInternalFrame.getTitle());
        this.bvzy = jInternalFrame;
    }

    public JInternalFrame syu() {
        return this.bvzy;
    }
}

