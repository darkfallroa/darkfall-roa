// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oxg
extends MouseAdapter {
    final /* synthetic */ oxc byyo;

    oxg(oxc oxc2) {
        this.byyo = oxc2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 1) {
            this.byyo.aar(mouseEvent);
        }
    }
}

