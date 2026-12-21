// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mvk
implements ActionListener {
    final /* synthetic */ mvg bnrn;

    mvk(mvg mvg2) {
        this.bnrn = mvg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bnrn.bnrg = null;
        this.bnrn.setVisible(false);
    }
}

