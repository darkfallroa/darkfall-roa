// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class naw
extends MouseAdapter {
    final /* synthetic */ nas bojm;

    naw(nas nas2) {
        this.bojm = nas2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        int n = this.bojm.bojh.locationToIndex(mouseEvent.getPoint());
        this.bojm.dvv(n);
    }
}

