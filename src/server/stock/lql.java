// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lql
implements ActionListener {
    final /* synthetic */ bjx aoY;

    lql(bjx bjx2) {
        this.aoY = bjx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bjx.a(this.aoY, actionEvent);
    }
}

