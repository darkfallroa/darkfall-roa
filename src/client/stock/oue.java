// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oue
extends MouseAdapter {
    final /* synthetic */ ouc bysr;

    oue(ouc ouc2) {
        this.bysr = ouc2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        this.bysr.aao(mouseEvent);
    }
}

