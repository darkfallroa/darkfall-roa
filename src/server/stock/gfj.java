// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gfj
implements ActionListener {
    final /* synthetic */ lij hhV;

    gfj(lij lij2) {
        this.hhV = lij2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lij.a(this.hhV, actionEvent);
    }
}

