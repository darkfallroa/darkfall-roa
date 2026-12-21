// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ofn
implements ActionListener {
    final /* synthetic */ ofm bxav;

    ofn(ofm ofm2) {
        this.bxav = ofm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxav.abv(actionEvent);
    }
}

