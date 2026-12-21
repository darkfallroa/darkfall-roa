// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pmj
implements ActionListener {
    final /* synthetic */ pmh caqc;

    pmj(pmh pmh2) {
        this.caqc = pmh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caqc.setVisible(false);
    }
}

