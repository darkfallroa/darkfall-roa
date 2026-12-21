// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class lvn
implements ActionListener {
    final /* synthetic */ hbz dSn;

    lvn(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = JOptionPane.showInternalInputDialog(hbz.d(this.dSn), "New Missile Info Name");
        if (string != null && !string.trim().equals("")) {
            int n2 = hbz.w(this.dSn);
            if (!string.startsWith("m_")) {
                string = "m_" + string;
            }
            if (!hbz.x(this.dSn).contains(string)) {
                aod aod2 = new aod();
                aod2.setName(string);
                aod2.setType(n2);
                hbz.t(this.dSn).put(string, aod2);
                hbz.t(this.dSn).put(new Integer(n2), aod2);
                hbz.x(this.dSn).add(string);
                hbz.s(this.dSn).setListData(hbz.x(this.dSn));
                hbz.s(this.dSn).revalidate();
            }
        }
    }
}

