// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class plt
extends MouseAdapter {
    final /* synthetic */ plq caov;

    plt(plq plq2) {
        this.caov = plq2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            this.caov.cafu.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.caov.caga.tfn())) {
                int n = this.caov.caga.tfl();
            }
        }
    }
}

