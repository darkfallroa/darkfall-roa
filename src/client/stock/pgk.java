// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class pgk
extends MouseAdapter {
    final /* synthetic */ pfv caam;

    pgk(pfv pfv2) {
        this.caam = pfv2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            this.caam.tyb();
            this.caam.tyc();
        }
    }
}

