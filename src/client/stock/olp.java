// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class olp
implements ActionListener {
    final /* synthetic */ olo bxof;

    olp(olo olo2) {
        this.bxof = olo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxof.aas(actionEvent);
    }
}

