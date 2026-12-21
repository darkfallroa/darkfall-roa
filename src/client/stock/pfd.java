// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import javax.swing.JOptionPane;

class pfd
extends MouseAdapter {
    final /* synthetic */ pev bzxe;

    pfd(pev pev2) {
        this.bzxe = pev2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (this.bzxe.bzwt != null && !this.bzxe.txt()) {
            JOptionPane.showInternalMessageDialog(this.bzxe.bzma, "You have To Specify A Missile Special Effect With Fired Type");
            this.bzxe.bzux.setSelectedValue(this.bzxe.bzwt.getName(), true);
            return;
        }
        Iterator iterator = this.bzxe.bzws.keySet().iterator();
        String string = (String)this.bzxe.bzux.getSelectedValue();
        if (string != null) {
            while (iterator.hasNext()) {
                Object k = iterator.next();
                if (!(k instanceof String) || !((String)k).equalsIgnoreCase(string)) continue;
                this.bzxe.bzwt = (cku)this.bzxe.bzws.get(string);
                nhv.aav(0, "SFMissileInfoEditor", "loadSelectedMissileInfo() SelectedMissileInfo " + String.valueOf(this.bzxe.bzwt));
                this.bzxe.txv();
            }
        }
    }
}

