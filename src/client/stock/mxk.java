// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mxk
implements ActionListener {
    final /* synthetic */ mxe bnyi;

    mxk(mxe mxe2) {
        this.bnyi = mxe2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bnyi.bnxy.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.bnyi.bnxy.size(); ++i) {
            ((mwr)this.bnyi.bnxy.get(i)).boo(false);
        }
    }
}

