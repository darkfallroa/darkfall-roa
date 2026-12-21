// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class spu
implements ActionListener {
    final /* synthetic */ spr cyvq;

    spu(spr spr2) {
        this.cyvq = spr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.cyvq.aah != null) {
            this.cyvq.csi(this.cyvq.aah);
        }
    }
}

