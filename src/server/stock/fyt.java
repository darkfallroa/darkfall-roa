// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fyt
implements ActionListener {
    final /* synthetic */ ing dTn;

    fyt(ing ing2) {
        this.dTn = ing2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ing.d(this.dTn, actionEvent);
    }
}

