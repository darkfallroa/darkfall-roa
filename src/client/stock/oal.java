// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oal
implements ActionListener {
    final /* synthetic */ oac bwmt;

    oal(oac oac2) {
        this.bwmt = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwmt.bwkn.clear();
        this.bwmt.tgp();
        if (this.bwmt.bwln != null) {
            this.bwmt.bwln.tga();
        }
    }
}

