// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;

class oqg
extends MouseMotionAdapter {
    private oqd byhg = null;
    final /* synthetic */ oqd byhh;

    public oqg(oqd oqd2, oqd oqd3) {
        this.byhh = oqd2;
        this.byhg = oqd3;
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        Point point = mouseEvent.getPoint();
        if (this.byhh.bygq == null || this.byhh.bygq.isEmpty()) {
            return;
        }
        this.byhh.bygv = null;
        for (SFMinimapMarker sFMinimapMarker : this.byhh.bygq) {
            Point point2 = sFMinimapMarker.tpu();
            Dimension dimension = sFMinimapMarker.tpx();
            int n = (int)((double)dimension.width / 2.0);
            int n2 = (int)((double)dimension.height / 2.0);
            Rectangle rectangle = new Rectangle(point2.x - n, point2.y - n2, dimension.width, dimension.height);
            if (!rectangle.contains(point)) continue;
            this.byhh.bygv = sFMinimapMarker;
            break;
        }
        this.byhg.repaint();
    }

    public void aaa(oqd oqd2) {
        this.byhg = oqd2;
    }
}

