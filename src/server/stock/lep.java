// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lep
implements ActionListener {
    final /* synthetic */ boy hOO;

    lep(boy boy2) {
        this.hOO = boy2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        boy.c(this.hOO, actionEvent);
    }
}

