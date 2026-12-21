// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ppw
implements ActionListener {
    final /* synthetic */ ppv cbbr;

    ppw(ppv ppv2) {
        this.cbbr = ppv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbbr.agn(actionEvent);
    }
}

