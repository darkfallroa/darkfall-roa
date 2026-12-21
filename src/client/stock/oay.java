// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

class oay
implements MouseWheelListener {
    final /* synthetic */ oac bwnn;
    final /* synthetic */ oaw bwno;

    oay(oaw oaw2, oac oac2) {
        this.bwno = oaw2;
        this.bwnn = oac2;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent mouseWheelEvent) {
        float f = 1.1f;
        float f2 = mouseWheelEvent.getWheelRotation();
        int n = Math.abs((int)f2);
        for (int i = 0; i < n; ++i) {
            if (f2 > 0.0f) {
                oac.Scale /= f;
                continue;
            }
            oac.Scale *= f;
        }
        this.bwno.repaint();
    }
}

