// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.LayoutManager;
import javax.swing.JPanel;

class dyt
extends JPanel
implements lkk {
    final /* synthetic */ bkz abr;

    public dyt(bkz bkz2, LayoutManager layoutManager) {
        this.abr = bkz2;
        super(layoutManager);
    }

    @Override
    public void a(String string, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropString called with String: " + string);
        jtz jtz2 = new jtz(string);
    }
}

