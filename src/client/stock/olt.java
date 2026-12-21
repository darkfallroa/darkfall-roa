// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class olt
implements ActionListener {
    final /* synthetic */ olo bxoj;

    olt(olo olo2) {
        this.bxoj = olo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxoj.add(actionEvent);
    }
}

