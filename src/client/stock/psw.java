// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psw
implements ActionListener {
    final /* synthetic */ psb cblw;

    psw(psb psb2) {
        this.cblw = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblw.udb();
    }
}

