// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.util.SFGamelogicInfo;

class phd
implements ActionListener {
    final /* synthetic */ pgr cacj;

    phd(pgr pgr2) {
        this.cacj = pgr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.cacj.bwrf.getSelectedIndex() != -1) {
            int n = SFGamelogicInfo.sby().arm((String)this.cacj.bwrf.getSelectedItem());
            this.cacj.edn(n);
        }
    }
}

