// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fqu
implements ActionListener {
    final /* synthetic */ kzz eoQ;

    fqu(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        kzz.h(this.eoQ).remove(kzz.i(this.eoQ));
        kzz.h(this.eoQ).remove(kzz.g(this.eoQ));
        kzz.j(this.eoQ).setVisible(true);
        kzz.h(this.eoQ).revalidate();
        kzz.h(this.eoQ).updateUI();
    }
}

