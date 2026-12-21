// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pha
implements ActionListener {
    final /* synthetic */ pgr cacg;

    pha(pgr pgr2) {
        this.cacg = pgr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cacg.rrt();
    }
}

