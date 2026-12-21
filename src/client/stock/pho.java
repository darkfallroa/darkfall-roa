// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class pho
extends MouseAdapter {
    final /* synthetic */ phh caei;

    pho(phh phh2) {
        this.caei = phh2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2) {
            this.caei.aaa(this.caei.cadp, this.caei.cadp.tof(), this.caei.cadp.tfa().getName());
        }
    }
}

