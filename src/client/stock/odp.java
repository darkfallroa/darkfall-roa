// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odp
implements ActionListener {
    final /* synthetic */ ocs bwvj;

    odp(ocs ocs2) {
        this.bwvj = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwvj.abm(actionEvent);
    }
}

