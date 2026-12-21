// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

class aaf
implements MouseWheelListener {
    final /* synthetic */ aad acl;

    aaf(aad aad2) {
        this.acl = aad2;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent mouseWheelEvent) {
        boolean bl = (mouseWheelEvent.getModifiers() & 0x80) != 0;
        boolean bl2 = (mouseWheelEvent.getModifiers() & 0x40) != 0;
        boolean bl3 = (mouseWheelEvent.getModifiers() & 0x200) != 0;
        int n = mouseWheelEvent.getWheelRotation();
        int n2 = n < 0 ? 309 : 308;
        n = Math.abs(n);
        for (int i = 0; i < n; ++i) {
            this.acl.aaa(true, n2, bl, bl2, bl3);
            this.acl.aaa(false, n2, bl, bl2, bl3);
        }
    }
}

