// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mxf
implements ActionListener {
    final /* synthetic */ mxe bnyd;

    mxf(mxe mxe2) {
        this.bnyd = mxe2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bnyd.bnxx.removeAll();
        if (this.bnyd.bnxt) {
            this.bnyd.bog(this.bnyd.bnxw.getText());
        } else {
            this.bnyd.boi(this.bnyd.bnxw.getText());
        }
    }
}

