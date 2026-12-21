// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class pcs
extends MouseAdapter {
    final /* synthetic */ pcr bzou;

    pcs(pcr pcr2) {
        this.bzou = pcr2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            this.bzou.tws();
            this.bzou.twt();
        }
    }
}

