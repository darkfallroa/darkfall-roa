// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class nbd
extends MouseAdapter {
    final /* synthetic */ nay bokb;

    nbd(nay nay2) {
        this.bokb = nay2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (this.bokb.bobo == "AS_Skill") {
                this.bokb.bobo = "";
                this.bokb.bojt.setBackground(this.bokb.bobn);
                this.bokb.bojt.select(0, 0);
            } else {
                this.bokb.bobo = "AS_Skill";
                this.bokb.bojt.setBackground(this.bokb.bobm);
                this.bokb.bojt.select(0, 0);
            }
            this.bokb.bnxs.bpc(this.bokb.bobo);
        }
    }
}

