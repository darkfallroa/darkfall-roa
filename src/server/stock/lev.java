// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lev
implements ActionListener {
    final /* synthetic */ boy hOO;

    lev(boy boy2) {
        this.hOO = boy2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        boy.b(this.hOO, actionEvent);
    }
}

