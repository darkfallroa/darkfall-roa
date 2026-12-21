// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class orh
extends MouseAdapter {
    final /* synthetic */ ora bymz;

    orh(ora ora2) {
        this.bymz = ora2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        this.bymz.aan(mouseEvent);
    }
}

