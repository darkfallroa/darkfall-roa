// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class spw
implements ActionListener {
    final /* synthetic */ spr cyvs;

    spw(spr spr2) {
        this.cyvs = spr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cyvs.cbb(false);
    }
}

