// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class kxx
implements ActionListener {
    final /* synthetic */ kea dEo;

    kxx(kea kea2) {
        this.dEo = kea2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.dEo.getDesktopPane().add(kea.e(this.dEo));
        kea.e(this.dEo).setVisible(true);
    }
}

