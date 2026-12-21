// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pse
implements ActionListener {
    final /* synthetic */ psb cbld;

    pse(psb psb2) {
        this.cbld = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbld.ahe(actionEvent);
    }
}

