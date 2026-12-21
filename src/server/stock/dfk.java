// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dfk
implements ActionListener {
    final /* synthetic */ clw cFm;

    dfk(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        clw.a(this.cFm, actionEvent);
    }
}

