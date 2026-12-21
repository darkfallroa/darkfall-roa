// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class gdr
extends MouseAdapter {
    final /* synthetic */ bjx aoY;

    gdr(bjx bjx2) {
        this.aoY = bjx2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            bjx.b(this.aoY).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(bjx.c(this.aoY).getList())) {
                int n2 = bjx.c(this.aoY).coW();
            }
        }
    }
}

