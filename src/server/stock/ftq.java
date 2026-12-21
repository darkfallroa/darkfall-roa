// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ftq
implements ActionListener {
    final /* synthetic */ ahw gmK;

    ftq(ahw ahw2) {
        this.gmK = ahw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ahw.c(this.gmK, actionEvent);
    }
}

