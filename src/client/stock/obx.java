// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.LayoutManager;
import java.util.List;
import javax.swing.JPanel;

class obx
extends JPanel
implements pvz,
pwd {
    final /* synthetic */ obj bwqs;

    public obx(obj obj2, LayoutManager layoutManager) {
        this.bwqs = obj2;
        super(layoutManager);
    }

    @Override
    public void aaa(String string, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropString called with String: " + string);
        lqo lqo2 = new lqo(string);
        this.bwqs.abq(lqo2);
    }

    @Override
    public void aaa(List list, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropFileList() : called with FileList: " + String.valueOf(list));
        for (lqo lqo2 : list) {
            this.bwqs.abq(lqo2);
        }
    }
}

