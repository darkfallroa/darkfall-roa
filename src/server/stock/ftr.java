// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ftr
implements ActionListener {
    final /* synthetic */ ahw gmK;

    ftr(ahw ahw2) {
        this.gmK = ahw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ahw.b(this.gmK, actionEvent);
    }
}

