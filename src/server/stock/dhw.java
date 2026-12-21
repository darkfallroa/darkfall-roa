// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dhw
implements ActionListener {
    final /* synthetic */ apt erX;

    dhw(apt apt2) {
        this.erX = apt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = apt.a(this.erX).getSelectedIndex();
        if (n2 != -1 && n2 < krn.g(this.erX.aOg).size() - 1) {
            String string = (String)krn.g(this.erX.aOg).remove(n2);
            krn.g(this.erX.aOg).add(n2 + 1, string);
            apt.a(this.erX).setSelectedIndex(n2 + 1);
        }
        apt.a(this.erX).updateUI();
    }
}

