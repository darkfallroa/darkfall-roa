// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dir
implements ActionListener {
    final /* synthetic */ fdw esq;

    dir(fdw fdw2) {
        this.esq = fdw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lrz lrz2 = new lrz(this.esq);
        lrz2.setLocation(fdw.a(this.esq).getX() + 5, fdw.a(this.esq).getY() + 5);
        lrz2.setVisible(true);
    }
}

