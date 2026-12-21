// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fyn
implements ActionListener {
    final /* synthetic */ ing dTn;

    fyn(ing ing2) {
        this.dTn = ing2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ing.a(this.dTn, actionEvent);
    }
}

