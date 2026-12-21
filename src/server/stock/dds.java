// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dds
implements ActionListener {
    final /* synthetic */ kzz eoQ;

    dds(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        switch (kzz.f(this.eoQ)) {
            case 1: {
                kzz.h(this.eoQ).remove(kzz.g(this.eoQ));
                kzz.h(this.eoQ).add((Component)kzz.i(this.eoQ), "Center");
                kzz.b(this.eoQ, 1);
                kzz.j(this.eoQ).setVisible(false);
                kzz.h(this.eoQ).revalidate();
                break;
            }
            case 2: {
                kzz.h(this.eoQ).remove(kzz.i(this.eoQ));
                kzz.h(this.eoQ).add((Component)kzz.g(this.eoQ), "Center");
                kzz.b(this.eoQ, 2);
                kzz.j(this.eoQ).setVisible(false);
                kzz.h(this.eoQ).revalidate();
            }
        }
    }
}

