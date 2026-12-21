// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mxh
implements ActionListener {
    final /* synthetic */ mxe bnyf;

    mxh(mxe mxe2) {
        this.bnyf = mxe2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bnyf.bnxt) {
            this.bnyf.ruq();
        } else {
            this.bnyf.rur();
        }
    }
}

