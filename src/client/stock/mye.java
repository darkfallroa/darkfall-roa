// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class mye
extends MouseAdapter {
    final /* synthetic */ mxv bobx;

    mye(mxv mxv2) {
        this.bobx = mxv2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (this.bobx.bobo == "OF_ReactionFunction") {
                this.bobx.bobo = "";
                this.bobx.bobb.setBackground(this.bobx.bobn);
                this.bobx.bobb.select(0, 0);
            } else {
                this.bobx.bobo = "OF_ReactionFunction";
                this.bobx.bobb.setBackground(this.bobx.bobm);
                this.bobx.bobb.select(0, 0);
                this.bobx.boax.setBackground(this.bobx.bobn);
            }
            this.bobx.bnxs.boz(this.bobx.bobo);
        }
    }
}

