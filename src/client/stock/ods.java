// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ods
implements ActionListener {
    final /* synthetic */ ocs bwvm;

    ods(ocs ocs2) {
        this.bwvm = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwvm.tio();
    }
}

