// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class lvp
implements ActionListener {
    final /* synthetic */ hbz dSn;

    lvp(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (hbz.c(this.dSn) != null) {
            String string = hbz.c(this.dSn).getName();
            int n2 = JOptionPane.showInternalConfirmDialog(hbz.d(this.dSn), "Do you Want To Remove Missile Info [" + string + "]");
            if (n2 == 0) {
                hbz.t(this.dSn).remove(string);
                hbz.x(this.dSn).remove(string);
                hbz.s(this.dSn).revalidate();
                hbz.y(this.dSn);
            }
        }
    }
}

