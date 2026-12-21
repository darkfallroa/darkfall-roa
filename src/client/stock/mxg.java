// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mxg
implements ActionListener {
    final /* synthetic */ mxe bnye;

    mxg(mxe mxe2) {
        this.bnye = mxe2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bnye.bnxt) {
            this.bnye.bof(this.bnye.bnxu.getSelectedItem().toString());
        }
    }
}

