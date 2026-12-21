// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oaf
implements ActionListener {
    final /* synthetic */ oac bwmn;

    oaf(oac oac2) {
        this.bwmn = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwmn.bwmg.remove(8192);
        this.bwmn.repaint();
    }
}

