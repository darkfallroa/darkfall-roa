// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class pmk
extends MouseAdapter {
    final /* synthetic */ pmh caqd;

    pmk(pmh pmh2) {
        this.caqd = pmh2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        this.caqd.aal(mouseEvent.getPoint());
    }
}

