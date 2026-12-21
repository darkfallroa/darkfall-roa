// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gjo
implements ActionListener {
    final /* synthetic */ bkz abr;

    gjo(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jbp jbp2 = new jbp(bkz.h(this.abr), bkz.c(this.abr));
        bkz.h(this.abr).aVC().add(jbp2);
        jbp2.setVisible(true);
    }
}

