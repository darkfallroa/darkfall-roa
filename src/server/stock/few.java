// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

class few
implements MouseWheelListener {
    final /* synthetic */ uo fZy;

    few(uo uo2) {
        this.fZy = uo2;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent mouseWheelEvent) {
        boolean bl2 = (mouseWheelEvent.getModifiers() & 0x80) != 0;
        boolean bl3 = (mouseWheelEvent.getModifiers() & 0x40) != 0;
        boolean bl4 = (mouseWheelEvent.getModifiers() & 0x200) != 0;
        int n2 = mouseWheelEvent.getWheelRotation();
        int n3 = n2 < 0 ? 309 : 308;
        n2 = Math.abs(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            uo.a(this.fZy, true, n3, bl2, bl3, bl4);
            uo.a(this.fZy, false, n3, bl2, bl3, bl4);
        }
    }
}

