// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzz
extends AbstractAction {
    final /* synthetic */ mzp bohr;

    mzz(mzp mzp2) {
        this.bohr = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bohr.kps.arm(this.bohr.bogl.getText());
        if (n <= 0) {
            return;
        }
        float f = this.bohr.bpv(this.bohr.bogm.getText());
        if (f <= 0.0f) {
            return;
        }
        float f2 = this.bohr.bpv(this.bohr.bogn.getText());
        if (f2 < 0.0f || f2 > 1.0f) {
            return;
        }
        boolean bl = this.bohr.bogs.isSelected();
        this.bohr.bohe.SkillType = n;
        this.bohr.bohe.SkillLevel = f;
        this.bohr.bohe.ubr = f2;
        this.bohr.bohe.ubs = bl;
        this.bohr.bnxs.rvb();
    }
}

