// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

class vt
implements MouseWheelListener {
    final /* synthetic */ jyb Ug;
    final /* synthetic */ ikq Uh;

    vt(ikq ikq2, jyb jyb2) {
        this.Uh = ikq2;
        this.Ug = jyb2;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent mouseWheelEvent) {
        float f2 = 1.2f;
        float f3 = mouseWheelEvent.getWheelRotation();
        int n2 = Math.abs((int)f3);
        for (int i2 = 0; i2 < n2; ++i2) {
            if (f3 > 0.0f) {
                jyb.Scale /= f2;
                continue;
            }
            jyb.Scale *= f2;
        }
        this.Uh.repaint();
    }
}

