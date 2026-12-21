// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class diq
implements ActionListener {
    final /* synthetic */ apt erX;

    diq(apt apt2) {
        this.erX = apt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jtz jtz2 = this.erX.aOg.cfs();
        krn.g(this.erX.aOg).add(jtz2.getAbsolutePath());
        apt.a(this.erX).updateUI();
    }
}

