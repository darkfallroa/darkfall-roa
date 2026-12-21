// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class spv
implements ActionListener {
    final /* synthetic */ spr cyvr;

    spv(spr spr2) {
        this.cyvr = spr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cyvr.cbb(true);
    }
}

