// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gkb
implements ActionListener {
    final /* synthetic */ bkz abr;

    gkb(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (bkz.m(this.abr).isSelected()) {
            dkh.c(0, this.getClass().getSimpleName(), "createStatesTab() : Selected!");
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "createStatesTab() : N O T   Selected!");
        }
    }
}

