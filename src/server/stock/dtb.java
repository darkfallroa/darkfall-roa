// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dtb
implements ActionListener {
    final /* synthetic */ egm eoF;

    dtb(egm egm2) {
        this.eoF = egm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        egm.e(this.eoF);
    }
}

