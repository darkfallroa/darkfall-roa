// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lso
implements ActionListener {
    final /* synthetic */ jtn ltm;

    lso(jtn jtn2) {
        this.ltm = jtn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jtn.a(this.ltm, actionEvent);
    }
}

