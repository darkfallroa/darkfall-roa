// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lwa
implements ActionListener {
    final /* synthetic */ hbz dSn;

    lwa(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hbz.p(this.dSn);
    }
}

