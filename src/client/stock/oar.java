// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oar
implements ActionListener {
    final /* synthetic */ oac bwmz;

    oar(oac oac2) {
        this.bwmz = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwmz.repaint();
    }
}

