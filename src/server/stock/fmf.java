// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fmf
implements ActionListener {
    final /* synthetic */ hvs dYV;

    fmf(hvs hvs2) {
        this.dYV = hvs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hvs.a(this.dYV, actionEvent);
    }
}

