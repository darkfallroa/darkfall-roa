// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JList;

class fvb
implements ActionListener {
    final /* synthetic */ JList gUS;
    final /* synthetic */ jah dB;

    fvb(jah jah2, JList jList) {
        this.dB = jah2;
        this.gUS = jList;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = this.gUS.getSelectedIndex();
        if (n2 < 0 || n2 >= jah.v(this.dB).size()) {
            return;
        }
        jah.v(this.dB).remove(n2);
        this.gUS.updateUI();
        jah.x(this.dB);
    }
}

