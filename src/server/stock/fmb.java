// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fmb
implements ActionListener {
    final /* synthetic */ hvs dYV;

    fmb(hvs hvs2) {
        this.dYV = hvs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hvs.d(this.dYV, actionEvent);
    }
}

