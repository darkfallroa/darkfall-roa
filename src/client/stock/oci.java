// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oci
implements ActionListener {
    final /* synthetic */ ocg bwrh;

    oci(ocg ocg2) {
        this.bwrh = ocg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwrh.aar(actionEvent);
    }
}

