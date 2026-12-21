// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class hi
extends MouseAdapter {
    final /* synthetic */ hua lC;

    hi(hua hua2) {
        this.lC = hua2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (hua.a(this.lC) == "FA_Function") {
                hua.a(this.lC, "");
                hua.k(this.lC).setBackground(hua.b(this.lC));
                hua.k(this.lC).select(0, 0);
            } else {
                hua.a(this.lC, "FA_Function");
                hua.k(this.lC).setBackground(hua.d(this.lC));
                hua.k(this.lC).select(0, 0);
            }
            hua.f(this.lC).jV(hua.a(this.lC));
        }
    }
}

