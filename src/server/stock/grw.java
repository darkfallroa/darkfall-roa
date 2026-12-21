// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class grw
implements ActionListener {
    final /* synthetic */ hjc hCq;

    grw(hjc hjc2) {
        this.hCq = hjc2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hjc.b(this.hCq, actionEvent);
    }
}

