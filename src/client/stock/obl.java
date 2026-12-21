// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class obl
implements ActionListener {
    final /* synthetic */ int bwqf;
    final /* synthetic */ obj bwqg;

    obl(obj obj2, int n) {
        this.bwqg = obj2;
        this.bwqf = n;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwqg.aab(actionEvent, this.bwqf);
    }
}

