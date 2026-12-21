// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dte
implements ActionListener {
    final /* synthetic */ egm eoF;

    dte(egm egm2) {
        this.eoF = egm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        egm.c(this.eoF);
    }
}

