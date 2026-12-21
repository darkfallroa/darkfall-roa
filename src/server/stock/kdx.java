// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class kdx
implements ActionListener {
    final /* synthetic */ bkz abr;

    kdx(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.abr.aa(actionEvent);
    }
}

