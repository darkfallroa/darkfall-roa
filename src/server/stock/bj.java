// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class bj
implements ActionListener {
    final /* synthetic */ gxw cq;

    bj(gxw gxw2) {
        this.cq = gxw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        gxw.a(this.cq, actionEvent);
    }
}

