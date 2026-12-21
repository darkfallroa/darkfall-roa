// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oud
extends MouseAdapter {
    final /* synthetic */ ouc bysq;

    oud(ouc ouc2) {
        this.bysq = ouc2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        this.bysq.aap(mouseEvent);
    }
}

