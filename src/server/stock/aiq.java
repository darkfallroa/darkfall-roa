// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class aiq
implements ActionListener {
    final /* synthetic */ bnt aAT;

    aiq(bnt bnt2) {
        this.aAT = bnt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bnt.c(this.aAT);
    }
}

