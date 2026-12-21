// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pek
extends KeyAdapter {
    final /* synthetic */ ped bzui;

    pek(ped ped2) {
        this.bzui = ped2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            int n = this.bzui.bzre.getSelectedRow();
            if (this.bzui.bzre.getModel().getValueAt(n, 4).toString().toLowerCase().equals("string")) {
                nhv.aav(0, "SFItemCreator", "keyReleased() *** Item Display Name Changed");
                afm afm2 = this.bzui.bztz.gvx().acx(1328);
                this.bzui.bzsr.setText(afm2.anl().toString());
            }
        }
    }
}

