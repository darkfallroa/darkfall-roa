// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class csr
implements ActionListener {
    final /* synthetic */ ccf dYT;

    csr(ccf ccf2) {
        this.dYT = ccf2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ccf.b(this.dYT, actionEvent);
    }
}

