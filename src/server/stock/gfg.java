// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gfg
implements ActionListener {
    final /* synthetic */ lij hhV;

    gfg(lij lij2) {
        this.hhV = lij2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lij.b(this.hhV, actionEvent);
    }
}

