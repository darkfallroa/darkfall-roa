// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class euf
extends MouseAdapter {
    final /* synthetic */ eyt frV;

    private euf(eyt eyt2) {
        this.frV = eyt2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            eyt.b(this.frV, null);
            Point point = mouseEvent.getPoint();
            if (eyt.b(this.frV) != null) {
                for (cq cq2 : eyt.b(this.frV)) {
                    Point point2 = cq2.bh();
                    Dimension dimension = cq2.getSize();
                    int n2 = (int)((double)dimension.width / 2.0);
                    int n3 = (int)((double)dimension.height / 2.0);
                    Rectangle rectangle = new Rectangle(point2.x - n2, point2.y - n3, dimension.width, dimension.height);
                    if (!rectangle.contains(point)) continue;
                    eyt.b(this.frV, cq2);
                    break;
                }
            }
            if (eyt.c(this.frV) == null && eyt.d(this.frV).XZ()) {
                SFVector3 sFVector3 = eyt.a(this.frV, point.x, point.y);
                eyt.b(this.frV, new cq());
                eyt.c(this.frV).n("Search Marker");
                eyt.c(this.frV).b(sFVector3);
                eyt.c(this.frV).m("No Desc File");
                eyt.c(this.frV).n("Search Here");
                eyt.c(this.frV).a(SFMinimapMarker$MarkerTypes.FREE);
            }
            if (eyt.c(this.frV) == null) {
                return;
            }
            eyt.d(this.frV).a(eyt.c(this.frV));
            if (mouseEvent.getClickCount() == 2) {
                if (eyt.c(this.frV).bg() == SFMinimapMarker$MarkerTypes.VENDOR) {
                    eyt.d(this.frV).c(eyt.c(this.frV));
                } else if (eyt.c(this.frV).bg() == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    eyt.d(this.frV).b(eyt.c(this.frV));
                }
            }
            return;
        }
        if (mouseEvent.getButton() == 3) {
            eyt.d(this.frV).XN();
        }
    }

    /* synthetic */ euf(eyt eyt2, gwj gwj2) {
        this(eyt2);
    }
}

