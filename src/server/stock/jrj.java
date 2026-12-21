// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class jrj
extends KeyAdapter {
    final /* synthetic */ kea dEo;

    jrj(kea kea2) {
        this.dEo = kea2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            int n2 = kea.l(this.dEo).getSelectedRow();
            if (kea.l(this.dEo).getModel().getValueAt(n2, 4).toString().toLowerCase().equals("string")) {
                dkh.c(0, "SFItemCreator", "keyReleased() *** Item Display Name Changed");
                dsy dsy2 = kea.m(this.dEo).aup().js(1328);
                kea.n(this.dEo).setText(dsy2.getValue().toString());
            }
        }
    }
}

