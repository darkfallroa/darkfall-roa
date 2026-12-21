// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oqc
extends MouseAdapter {
    final /* synthetic */ ops bygj;
    final /* synthetic */ oqa bygk;

    oqc(oqa oqa2, ops ops2) {
        this.bygk = oqa2;
        this.bygj = ops2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        int n = (int)mouseEvent.getPoint().getX();
        if (Math.abs(this.bygk.bygg.byft - n) <= 3) {
            this.bygk.byge = true;
        } else if (Math.abs(this.bygk.bygg.byfu - n) <= 3) {
            this.bygk.bygf = true;
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        this.bygk.bygf = false;
        this.bygk.byge = false;
    }
}

