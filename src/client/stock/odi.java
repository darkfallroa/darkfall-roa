// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odi
implements ActionListener {
    final /* synthetic */ ocs bwvc;

    odi(ocs ocs2) {
        this.bwvc = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bwvc.bwuc.isSelected()) {
            nhv.aav(0, this.getClass().getSimpleName(), "createStatesTab() : Selected!");
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "createStatesTab() : N O T   Selected!");
        }
    }
}

