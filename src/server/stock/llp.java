// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class llp
extends MouseAdapter {
    final /* synthetic */ iic lnk;

    llp(iic iic2) {
        this.lnk = iic2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        int n2 = iic.b(this.lnk).locationToIndex(mouseEvent.getPoint());
        iic.a(this.lnk, n2);
    }
}

