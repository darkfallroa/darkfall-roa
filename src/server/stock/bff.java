// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class bff
implements ActionListener {
    final /* synthetic */ adr aJb;

    bff(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        adr.a(this.aJb, adr.g(this.aJb));
    }
}

