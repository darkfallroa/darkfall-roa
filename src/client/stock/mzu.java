// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

class mzu
extends AbstractAction {
    final /* synthetic */ mzp bohm;

    mzu(mzp mzp2) {
        this.bohm = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bohm.ResourceTree.arm(this.bohm.boga.getText());
        if (n <= 0) {
            return;
        }
        int n2 = this.bohm.bpw(this.bohm.bogb.getText());
        if (n2 <= 0) {
            return;
        }
        float f = this.bohm.bpv(this.bohm.bogc.getText());
        if (f < -1.0f || f > 1.0f) {
            return;
        }
        float f2 = this.bohm.bpv(this.bohm.bogd.getText());
        if (f2 <= 0.0f) {
            return;
        }
        int n3 = this.bohm.ResourceTree.arm(this.bohm.boge.getText());
        if (!this.bohm.ResourceTree.adz(n3, SFResourceConstants.ucl)) {
            return;
        }
        this.bohm.bohb.aai(n);
        this.bohm.bohb.akx(n2);
        this.bohm.bohb.akb(f);
        this.bohm.bohb.akc(f2);
        this.bohm.bohb.bqk(n3);
        this.bohm.bnxs.rvb();
    }
}

