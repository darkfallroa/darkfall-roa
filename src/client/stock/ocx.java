// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ocx
implements ActionListener {
    final /* synthetic */ ocs bwus;

    ocx(ocs ocs2) {
        this.bwus = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwus.abf(actionEvent);
    }
}

