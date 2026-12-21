// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class fls
extends MouseAdapter {
    final /* synthetic */ bbl ggz;

    fls(bbl bbl2) {
        this.ggz = bbl2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 1) {
            bbl.d(this.ggz);
        }
    }
}

