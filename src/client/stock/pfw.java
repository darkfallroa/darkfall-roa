// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class pfw
extends MouseAdapter {
    final /* synthetic */ pfv bzzy;

    pfw(pfv pfv2) {
        this.bzzy = pfv2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            this.bzzy.tyd();
            this.bzzy.tye();
        }
    }
}

