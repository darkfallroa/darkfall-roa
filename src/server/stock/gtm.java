// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class gtm
extends MouseAdapter {
    final /* synthetic */ ggg hFB;

    gtm(ggg ggg2) {
        this.hFB = ggg2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (ggg.a(this.hFB) == "ParentResource") {
                ggg.a(this.hFB, "");
                ggg.c(this.hFB).setBackground(ggg.b(this.hFB));
                ggg.c(this.hFB).select(0, 0);
            } else {
                ggg.a(this.hFB, "ParentResource");
                ggg.c(this.hFB).setBackground(ggg.d(this.hFB));
                ggg.c(this.hFB).select(0, 0);
            }
            ggg.e(this.hFB).jX(ggg.a(this.hFB));
        }
    }
}

