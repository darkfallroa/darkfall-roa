// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fuw
implements ActionListener {
    final /* synthetic */ jah dB;

    fuw(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dlg dlg2;
        int n2;
        if (actionEvent.getSource() instanceof dlg && (n2 = (dlg2 = (dlg)actionEvent.getSource()).getSelectedIndex()) != -1) {
            hcr.a(dlg2.aqE(), this.dB.bNs(), n2);
            jah.u(this.dB);
        }
    }
}

