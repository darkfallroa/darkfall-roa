// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

class emi
extends MouseMotionAdapter {
    private eyt frU = null;
    final /* synthetic */ eyt frV;

    public emi(eyt eyt2, eyt eyt3) {
        this.frV = eyt2;
        this.frU = eyt3;
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        Point point = mouseEvent.getPoint();
        if (eyt.b(this.frV) == null || eyt.b(this.frV).isEmpty()) {
            return;
        }
        eyt.a(this.frV, null);
        for (cq cq2 : eyt.b(this.frV)) {
            Point point2 = cq2.bh();
            Dimension dimension = cq2.getSize();
            int n2 = (int)((double)dimension.width / 2.0);
            int n3 = (int)((double)dimension.height / 2.0);
            Rectangle rectangle = new Rectangle(point2.x - n2, point2.y - n3, dimension.width, dimension.height);
            if (!rectangle.contains(point)) continue;
            eyt.a(this.frV, cq2);
            break;
        }
        this.frU.repaint();
    }

    public void a(eyt eyt2) {
        this.frU = eyt2;
    }
}

