// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class phm
extends MouseAdapter {
    final /* synthetic */ phh caeg;

    phm(phh phh2) {
        this.caeg = phh2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2) {
            this.caeg.aaa(this.caeg.cade, this.caeg.cade.tof(), this.caeg.cade.tfa().getName());
        }
    }
}

