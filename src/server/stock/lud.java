// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lud
implements ActionListener {
    final /* synthetic */ anb luE;

    lud(anb anb2) {
        this.luE = anb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        anb.d(this.luE, actionEvent);
    }
}

