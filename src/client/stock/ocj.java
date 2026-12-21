// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ocj
implements ActionListener {
    final /* synthetic */ ocg bwri;

    ocj(ocg ocg2) {
        this.bwri = ocg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwri.abc(actionEvent);
    }
}

