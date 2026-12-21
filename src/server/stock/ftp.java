// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ftp
implements ActionListener {
    final /* synthetic */ ahw gmK;

    ftp(ahw ahw2) {
        this.gmK = ahw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ahw.a(this.gmK, actionEvent);
    }
}

