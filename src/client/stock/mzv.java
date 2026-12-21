// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

class mzv
extends AbstractAction {
    final /* synthetic */ mzp bohn;

    mzv(mzp mzp2) {
        this.bohn = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bohn.bnxs.ruv();
        if (string == null || string.trim().equals("")) {
            return;
        }
        int n = this.bohn.ResourceTree.arm(string);
        if (!this.bohn.ResourceTree.adz(n, SFResourceConstants.ucl)) {
            return;
        }
        this.bohn.boge.setText(string);
    }
}

