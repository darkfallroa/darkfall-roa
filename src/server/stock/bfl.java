// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class bfl
implements ActionListener {
    final /* synthetic */ adr aJb;

    bfl(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        adr.c(this.aJb);
    }
}

