// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Insets;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import spenefett.util.SFPoint;

class aah
implements MouseMotionListener {
    final /* synthetic */ aad aco;

    aah(aad aad2) {
        this.aco = aad2;
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        Insets insets = this.aco.abs.getInsets();
        SFPoint sFPoint = new SFPoint(mouseEvent.getX() - insets.left, mouseEvent.getY() - insets.top);
        this.aco.aab(sFPoint);
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        Insets insets = this.aco.abs.getInsets();
        SFPoint sFPoint = new SFPoint(mouseEvent.getX() - insets.left, mouseEvent.getY() - insets.top);
        this.aco.aab(sFPoint);
    }
}

