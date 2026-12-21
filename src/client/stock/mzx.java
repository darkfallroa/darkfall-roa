// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzx
extends AbstractAction {
    final /* synthetic */ mzp bohp;

    mzx(mzp mzp2) {
        this.bohp = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bohp.ResourceTree.arm(this.bohp.bogi.getText());
        if (n <= 0) {
            return;
        }
        int n2 = this.bohp.bpw(this.bohp.bogj.getText());
        if (n2 <= 0) {
            return;
        }
        float f = this.bohp.bpv(this.bohp.bogk.getText());
        if (f < 0.0f || f > 10.0f) {
            return;
        }
        this.bohp.bohd.ResourceType = n;
        this.bohp.bohd.gjm = n2;
        this.bohp.bohd.uao = f;
        this.bohp.bnxs.rvb();
    }
}

