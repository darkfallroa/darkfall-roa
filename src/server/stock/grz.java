// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class grz
implements ActionListener {
    final /* synthetic */ hjc hCq;

    grz(hjc hjc2) {
        this.hCq = hjc2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hjc.c(this.hCq, actionEvent);
    }
}

