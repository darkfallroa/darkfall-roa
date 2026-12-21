// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pam
implements ActionListener {
    final /* synthetic */ ozk bzho;

    pam(ozk ozk2) {
        this.bzho = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzho.aen(actionEvent.getSource());
    }
}

