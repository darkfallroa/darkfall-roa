// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pjp
implements ActionListener {
    final /* synthetic */ pjl cait;

    pjp(pjl pjl2) {
        this.cait = pjl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cait.aan(actionEvent);
    }
}

