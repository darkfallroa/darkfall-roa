// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dip
implements ActionListener {
    final /* synthetic */ fdw esq;

    dip(fdw fdw2) {
        this.esq = fdw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cdi cdi2 = new cdi(fdw.b(this.esq));
        cdi2.a(fdw.a(this.esq));
        fdw.a(this.esq).aVC().add(cdi2);
        cdi2.setVisible(true);
    }
}

