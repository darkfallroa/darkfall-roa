// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fks
implements ActionListener {
    final /* synthetic */ mi ggf;

    fks(mi mi2) {
        this.ggf = mi2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        mi.a(this.ggf, actionEvent);
    }
}

