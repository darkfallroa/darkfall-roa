// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class prv
extends MouseAdapter {
    final /* synthetic */ prr cbff;

    prv(prr prr2) {
        this.cbff = prr2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 1) {
            this.cbff.ucu();
        }
    }
}

