// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ozp
implements ActionListener {
    final /* synthetic */ ozk bzgo;

    ozp(ozk ozk2) {
        this.bzgo = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzgo.bwm(actionEvent.getActionCommand());
    }
}

