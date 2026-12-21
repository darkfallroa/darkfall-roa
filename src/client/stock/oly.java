// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oly
implements ActionListener {
    final /* synthetic */ olw bxov;

    oly(olw olw2) {
        this.bxov = olw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxov.tip();
    }
}

