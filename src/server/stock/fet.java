// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Insets;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import spenefett.util.SFPoint;

class fet
implements MouseMotionListener {
    final /* synthetic */ uo fZy;

    fet(uo uo2) {
        this.fZy = uo2;
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        Insets insets = uo.a(this.fZy).getInsets();
        SFPoint sFPoint = new SFPoint(mouseEvent.getX() - insets.left, mouseEvent.getY() - insets.top);
        uo.a(this.fZy, sFPoint);
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        Insets insets = uo.a(this.fZy).getInsets();
        SFPoint sFPoint = new SFPoint(mouseEvent.getX() - insets.left, mouseEvent.getY() - insets.top);
        uo.a(this.fZy, sFPoint);
    }
}

