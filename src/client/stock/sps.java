// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class sps
implements ActionListener {
    final /* synthetic */ spr cyvo;

    sps(spr spr2) {
        this.cyvo = spr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cyvo.csi(this.cyvo.cyvb.getText().trim().toLowerCase());
    }
}

