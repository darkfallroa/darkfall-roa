// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psy
implements ActionListener {
    final /* synthetic */ psb cbly;

    psy(psb psb2) {
        this.cbly = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbly.ahp(actionEvent);
    }
}

