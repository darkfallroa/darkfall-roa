// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ptu
implements ActionListener {
    final /* synthetic */ psb cbna;

    ptu(psb psb2) {
        this.cbna = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbna.ahn(actionEvent);
    }
}

