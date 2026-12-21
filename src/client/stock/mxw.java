// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class mxw
extends MouseAdapter {
    final /* synthetic */ mxv bobp;

    mxw(mxv mxv2) {
        this.bobp = mxv2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (this.bobp.bobo == "ParentFunction") {
                this.bobp.bobo = "";
                this.bobp.boax.setBackground(this.bobp.bobn);
                this.bobp.boax.select(0, 0);
            } else {
                this.bobp.bobo = "ParentFunction";
                this.bobp.boax.setBackground(this.bobp.bobm);
                this.bobp.boax.select(0, 0);
                this.bobp.bobb.setBackground(this.bobp.bobn);
            }
            this.bobp.bnxs.boz(this.bobp.bobo);
        }
    }
}

