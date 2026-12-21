// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jrb
implements ActionListener {
    final /* synthetic */ kea dEo;

    jrb(kea kea2) {
        this.dEo = kea2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        switch (kea.h(this.dEo).getSelectedIndex()) {
            case 0: {
                kea.a(this.dEo, 0);
                break;
            }
            case 1: {
                kea.a(this.dEo, 1);
                break;
            }
            case 2: {
                kea.a(this.dEo, 2);
            }
        }
    }
}

