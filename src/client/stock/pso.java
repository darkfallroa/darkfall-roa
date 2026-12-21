// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pso
implements ActionListener {
    final /* synthetic */ psb cbln;

    pso(psb psb2) {
        this.cbln = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbln.ahc(actionEvent);
    }
}

