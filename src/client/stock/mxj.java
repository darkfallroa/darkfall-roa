// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mxj
implements ActionListener {
    final /* synthetic */ mxe bnyh;

    mxj(mxe mxe2) {
        this.bnyh = mxe2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bnyh.setVisible(false);
    }
}

