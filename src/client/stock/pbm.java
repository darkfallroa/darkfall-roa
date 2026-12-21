// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pbm
implements ActionListener {
    final /* synthetic */ ozk bzjm;
    final /* synthetic */ pbl bzjn;

    pbm(pbl pbl2, ozk ozk2) {
        this.bzjn = pbl2;
        this.bzjm = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzjn.twa();
    }
}

