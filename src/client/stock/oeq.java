// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oeq
implements ActionListener {
    final /* synthetic */ oen bwys;

    oeq(oen oen2) {
        this.bwys = oen2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwys.acc(actionEvent);
    }
}

