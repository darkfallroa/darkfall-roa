// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class aap
extends MouseAdapter {
    final /* synthetic */ iry acb;

    aap(iry iry2) {
        this.acb = iry2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (iry.a(this.acb) == "AS_Skill") {
                iry.a(this.acb, "");
                iry.h(this.acb).setBackground(iry.b(this.acb));
                iry.h(this.acb).select(0, 0);
            } else {
                iry.a(this.acb, "AS_Skill");
                iry.h(this.acb).setBackground(iry.d(this.acb));
                iry.h(this.acb).select(0, 0);
            }
            iry.e(this.acb).jY(iry.a(this.acb));
        }
    }
}

