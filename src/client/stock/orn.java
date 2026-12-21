// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class orn
implements ActionListener {
    final /* synthetic */ orl bynk;

    orn(orl orl2) {
        this.bynk = orl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bynk.aas(actionEvent);
    }
}

