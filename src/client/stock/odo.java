// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odo
implements ActionListener {
    final /* synthetic */ ocs bwvi;

    odo(ocs ocs2) {
        this.bwvi = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwvi.abh(actionEvent);
    }
}

