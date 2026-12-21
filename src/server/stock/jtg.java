// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.LayoutManager;
import javax.swing.JPanel;

class jtg
extends JPanel
implements lkk {
    final /* synthetic */ aoq ii;

    public jtg(aoq aoq2, LayoutManager layoutManager) {
        this.ii = aoq2;
        super(layoutManager);
    }

    @Override
    public void a(String string, double d2, double d3) {
        jtz jtz2 = new jtz(string);
        this.ii.v(jtz2);
    }
}

