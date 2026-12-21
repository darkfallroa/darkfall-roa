// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import spenefett.util.SFGamelogicInfo;

class mxi
implements ActionListener {
    final /* synthetic */ mxe bnyg;

    mxi(mxe mxe2) {
        this.bnyg = mxe2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bnyg.bnxs.rvo();
        if (this.bnyg.bnxt) {
            this.bnyg.bnxs.rvj();
            int n = JOptionPane.showConfirmDialog(this.bnyg, "Do you want to save SpecialEffects as well", "Save specialeffects confirmation", 0);
            if (n == 0) {
                this.bnyg.bnxs.abg(SFGamelogicInfo.jde());
            }
        }
    }
}

