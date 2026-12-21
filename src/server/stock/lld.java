// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.LayoutManager;
import java.util.List;
import javax.swing.JPanel;

class lld
extends JPanel
implements aln,
lkk {
    final /* synthetic */ ahw gmK;

    public lld(ahw ahw2, LayoutManager layoutManager) {
        this.gmK = ahw2;
        super(layoutManager);
    }

    @Override
    public void a(String string, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropString called with String: " + string);
        jtz jtz2 = new jtz(string);
        ahw.a(this.gmK, jtz2);
    }

    @Override
    public void a(List list, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropFileList() : called with FileList: " + list);
        for (jtz jtz2 : list) {
            ahw.a(this.gmK, jtz2);
        }
    }
}

