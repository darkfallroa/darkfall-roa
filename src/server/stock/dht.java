// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dht
implements ActionListener {
    final /* synthetic */ apt erX;

    dht(apt apt2) {
        this.erX = apt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = apt.a(this.erX).getSelectedIndex();
        if (n2 != -1) {
            krn.g(this.erX.aOg).remove(n2);
        }
        apt.a(this.erX).updateUI();
    }
}

