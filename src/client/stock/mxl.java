// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mxl
implements ActionListener {
    final /* synthetic */ mxe bnyj;

    mxl(mxe mxe2) {
        this.bnyj = mxe2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bnyj.bnxy.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.bnyj.bnxy.size(); ++i) {
            ((mwr)this.bnyj.bnxy.get(i)).boo(true);
        }
    }
}

