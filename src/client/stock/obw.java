// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class obw
implements ActionListener {
    final /* synthetic */ int bwqq;
    final /* synthetic */ obj bwqr;

    obw(obj obj2, int n) {
        this.bwqr = obj2;
        this.bwqq = n;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwqr.aaa(actionEvent, this.bwqq);
    }
}

