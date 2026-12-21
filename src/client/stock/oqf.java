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
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class oqf
extends MouseAdapter {
    final /* synthetic */ oqd byhf;

    oqf(oqd oqd2) {
        this.byhf = oqd2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            this.byhf.bygw = null;
            Point point = mouseEvent.getPoint();
            if (this.byhf.bygq != null) {
                for (SFMinimapMarker sFMinimapMarker : this.byhf.bygq) {
                    Point point2 = sFMinimapMarker.tpu();
                    Dimension dimension = sFMinimapMarker.tpx();
                    int n = (int)((double)dimension.width / 2.0);
                    int n2 = (int)((double)dimension.height / 2.0);
                    Rectangle rectangle = new Rectangle(point2.x - n, point2.y - n2, dimension.width, dimension.height);
                    if (!rectangle.contains(point)) continue;
                    this.byhf.bygw = sFMinimapMarker;
                    break;
                }
            }
            if (this.byhf.bygw == null && this.byhf.bygl.tuc()) {
                SFVector3 sFVector3 = this.byhf.akj(point.x, point.y);
                this.byhf.bygw = new SFMinimapMarker();
                this.byhf.bygw.aaj("Search Marker");
                this.byhf.bygw.ala(sFVector3);
                this.byhf.bygw.amd("No Desc File");
                this.byhf.bygw.aaj("Search Here");
                this.byhf.bygw.aaa(SFMinimapMarker$MarkerTypes.FREE);
            }
            if (this.byhf.bygw == null) {
                return;
            }
            this.byhf.bygl.aaa(this.byhf.bygw);
            if (mouseEvent.getClickCount() == 2) {
                if (this.byhf.bygw.tpt() == SFMinimapMarker$MarkerTypes.VENDOR) {
                    this.byhf.bygl.aac(this.byhf.bygw);
                } else if (this.byhf.bygw.tpt() == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    this.byhf.bygl.aab(this.byhf.bygw);
                }
            }
            return;
        }
        if (mouseEvent.getButton() == 3) {
            this.byhf.bygl.ttq();
        }
    }
}

