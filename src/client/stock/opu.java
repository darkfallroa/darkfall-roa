// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class opu
implements ActionListener {
    final /* synthetic */ ops byfx;

    opu(ops ops2) {
        this.byfx = ops2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byfx.tpk();
    }
}

