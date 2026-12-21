// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fqs
implements ActionListener {
    final /* synthetic */ kzz eoQ;

    fqs(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        kzz.c(this.eoQ, 1);
        kzz.a(this.eoQ, true);
    }
}

