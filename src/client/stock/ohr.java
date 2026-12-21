// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ohr
implements ActionListener {
    final /* synthetic */ ohp bxfb;

    ohr(ohp ohp2) {
        this.bxfb = ohp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxfb.ach(actionEvent);
    }
}

