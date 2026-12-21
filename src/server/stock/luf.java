// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class luf
implements ActionListener {
    final /* synthetic */ anb luE;

    luf(anb anb2) {
        this.luE = anb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        anb.c(this.luE, actionEvent);
    }
}

