// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class alz
implements ActionListener {
    final /* synthetic */ dxd aHr;

    alz(dxd dxd2) {
        this.aHr = dxd2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dxd.a(this.aHr, actionEvent);
    }
}

