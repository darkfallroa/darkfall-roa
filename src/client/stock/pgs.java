// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pgs
implements ActionListener {
    final /* synthetic */ pgr cabn;

    pgs(pgr pgr2) {
        this.cabn = pgr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cabn.tym();
    }
}

