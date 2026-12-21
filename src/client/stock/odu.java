// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odu
implements ActionListener {
    final /* synthetic */ ocs bwvo;

    odu(ocs ocs2) {
        this.bwvo = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwvo.tim();
    }
}

