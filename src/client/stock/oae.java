// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oae
implements ActionListener {
    final /* synthetic */ oac bwmm;

    oae(oac oac2) {
        this.bwmm = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwmm.repaint();
    }
}

