// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class kin
implements ActionListener {
    final /* synthetic */ bwc aze;

    kin(bwc bwc2) {
        this.aze = bwc2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bwc.i(this.aze, actionEvent);
    }
}

