// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oao
implements ActionListener {
    final /* synthetic */ oac bwmw;

    oao(oac oac2) {
        this.bwmw = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwmw.bwmg.remove(1);
        this.bwmw.repaint();
    }
}

