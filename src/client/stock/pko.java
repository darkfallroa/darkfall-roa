// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pko
implements ActionListener {
    final /* synthetic */ pkj cakt;

    pko(pkj pkj2) {
        this.cakt = pkj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cakt.agk(actionEvent);
    }
}

