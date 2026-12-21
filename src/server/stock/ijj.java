// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class ijj
extends MouseAdapter {
    final /* synthetic */ con eIe;

    ijj(con con2) {
        this.eIe = con2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        con.a((con)this.eIe, (MouseEvent)mouseEvent);
    }
}

