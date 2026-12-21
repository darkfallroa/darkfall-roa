// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class dam
extends MouseAdapter {
    final /* synthetic */ lfw dSR;

    private dam(lfw lfw2) {
        this.dSR = lfw2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 1) {
            lfw.a(this.dSR, mouseEvent);
        }
    }

    /* synthetic */ dam(lfw lfw2, eez eez2) {
        this(lfw2);
    }
}

