// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jzb
implements ActionListener {
    final /* synthetic */ jyb ejd;

    jzb(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.ejd.repaint();
    }
}

