// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odt
implements ActionListener {
    final /* synthetic */ ocs bwvn;

    odt(ocs ocs2) {
        this.bwvn = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwvn.tip();
    }
}

