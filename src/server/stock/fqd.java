// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fqd
implements ActionListener {
    final /* synthetic */ int efZ;
    final /* synthetic */ ahw gmK;

    fqd(ahw ahw2, int n2) {
        this.gmK = ahw2;
        this.efZ = n2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ahw.a(this.gmK, actionEvent, this.efZ);
    }
}

