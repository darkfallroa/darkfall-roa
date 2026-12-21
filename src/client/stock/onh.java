// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class onh
implements ActionListener {
    final /* synthetic */ onf bxrt;

    onh(onf onf2) {
        this.bxrt = onf2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxrt.ado(actionEvent);
    }
}

