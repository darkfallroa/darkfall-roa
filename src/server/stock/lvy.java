// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import javax.swing.JOptionPane;

class lvy
extends MouseAdapter {
    final /* synthetic */ hbz dSn;

    lvy(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (hbz.c(this.dSn) != null && !hbz.r(this.dSn)) {
            JOptionPane.showInternalMessageDialog(hbz.d(this.dSn), "You have To Specify A Missile Special Effect With Fired Type");
            hbz.s(this.dSn).setSelectedValue(hbz.c(this.dSn).getName(), true);
            return;
        }
        Iterator iterator = hbz.t(this.dSn).keySet().iterator();
        String string = (String)hbz.s(this.dSn).getSelectedValue();
        if (string != null) {
            while (iterator.hasNext()) {
                Object k2 = iterator.next();
                if (!(k2 instanceof String) || !((String)k2).equalsIgnoreCase(string)) continue;
                hbz.a(this.dSn, (aod)hbz.t(this.dSn).get(string));
                dkh.c(0, "SFMissileInfoEditor", "loadSelectedMissileInfo() SelectedMissileInfo " + hbz.c(this.dSn));
                hbz.u(this.dSn);
            }
        }
    }
}

