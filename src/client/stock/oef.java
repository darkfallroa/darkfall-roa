// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oef
implements ActionListener {
    final /* synthetic */ oec bwxe;

    oef(oec oec2) {
        this.bwxe = oec2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwxe.abs(actionEvent);
    }
}

