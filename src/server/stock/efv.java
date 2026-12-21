// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class efv
implements ActionListener {
    final /* synthetic */ bkt fiJ;

    efv(bkt bkt2) {
        this.fiJ = bkt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bkt.a(this.fiJ, actionEvent);
    }
}

