// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oaa
implements ActionListener {
    final /* synthetic */ nzz bwkg;

    oaa(nzz nzz2) {
        this.bwkg = nzz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwkg.tfy();
    }
}

