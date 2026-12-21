// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mwh
implements ActionListener {
    final /* synthetic */ mwg bnvb;

    mwh(mwg mwg2) {
        this.bnvb = mwg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bnvb.dvl(this.bnvb.bnuv.getSelectedIndex());
    }
}

