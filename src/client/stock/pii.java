// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pii
implements ActionListener {
    final /* synthetic */ pif cagl;

    pii(pif pif2) {
        this.cagl = pif2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cagl.abb(actionEvent);
    }
}

