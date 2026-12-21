// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.LayoutManager;
import javax.swing.JPanel;

class iu
extends JPanel
implements lkk {
    final /* synthetic */ dzb oF;

    public iu(dzb dzb2, LayoutManager layoutManager) {
        this.oF = dzb2;
        super(layoutManager);
    }

    @Override
    public void a(String string, double d2, double d3) {
        jtz jtz2 = new jtz(string);
        ((hvv)dzb.c(this.oF).getModel()).ad(jtz2);
    }
}

