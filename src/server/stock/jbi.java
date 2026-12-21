// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class jbi
extends MouseAdapter {
    final /* synthetic */ hnn iVB;

    jbi(hnn hnn2) {
        this.iVB = hnn2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() != 4) {
            if (mouseEvent.getModifiers() != 16 || mouseEvent.getClickCount() == 2) {
                // empty if block
            }
        }
    }
}

