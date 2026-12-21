// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class amy
implements ActionListener {
    final /* synthetic */ drp aJc;

    amy(drp drp2) {
        this.aJc = drp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        drp.a(this.aJc, actionEvent);
    }
}

