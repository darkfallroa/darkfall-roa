// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oam
implements ActionListener {
    final /* synthetic */ oac bwmu;

    oam(oac oac2) {
        this.bwmu = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwmu.tgv();
    }
}

