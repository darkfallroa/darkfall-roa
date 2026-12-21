// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odm
implements ActionListener {
    final /* synthetic */ ocs bwvg;

    odm(ocs ocs2) {
        this.bwvg = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwvg.abl(actionEvent);
    }
}

