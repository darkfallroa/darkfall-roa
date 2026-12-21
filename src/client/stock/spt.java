// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class spt
implements ActionListener {
    final /* synthetic */ spr cyvp;

    spt(spr spr2) {
        this.cyvp = spr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cyvp.cyvh.repaint();
    }
}

