// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pag
implements ActionListener {
    final /* synthetic */ ozk bzhi;

    pag(ozk ozk2) {
        this.bzhi = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhi.aer(actionEvent.getSource());
    }
}

