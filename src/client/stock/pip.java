// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pip
implements ActionListener {
    final /* synthetic */ pio cagt;

    pip(pio pio2) {
        this.cagt = pio2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cagt.afx(actionEvent);
    }
}

