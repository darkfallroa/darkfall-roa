// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class fgo
extends MouseAdapter {
    final /* synthetic */ kom gbY;

    fgo(kom kom2) {
        this.gbY = kom2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2) {
            kom.a(this.gbY);
        }
    }
}

