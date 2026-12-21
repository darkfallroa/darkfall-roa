// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class hbo
implements ActionListener {
    final /* synthetic */ ims hQX;

    hbo(ims ims2) {
        this.hQX = ims2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ims.a(this.hQX, actionEvent);
    }
}

