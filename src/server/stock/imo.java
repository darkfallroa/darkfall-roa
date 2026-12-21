// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class imo
implements ActionListener {
    final /* synthetic */ gcb eKJ;

    imo(gcb gcb2) {
        this.eKJ = gcb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        gcb.c(this.eKJ, actionEvent);
    }
}

