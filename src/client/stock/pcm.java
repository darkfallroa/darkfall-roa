// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pcm
implements ActionListener {
    final /* synthetic */ pck bzlo;

    pcm(pck pck2) {
        this.bzlo = pck2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzlo.aam(actionEvent);
    }
}

