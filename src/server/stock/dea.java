// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class dea
extends MouseAdapter {
    final /* synthetic */ kzz eoQ;

    dea(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            kzz.c(this.eoQ);
            kzz.d(this.eoQ);
        }
    }
}

