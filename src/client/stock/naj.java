// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class naj
extends MouseAdapter {
    final /* synthetic */ nai boir;

    naj(nai nai2) {
        this.boir = nai2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (this.boir.bobo == "ParentResource") {
                this.boir.bobo = "";
                this.boir.boih.setBackground(this.boir.bobn);
                this.boir.boih.select(0, 0);
            } else {
                this.boir.bobo = "ParentResource";
                this.boir.boih.setBackground(this.boir.bobm);
                this.boir.boih.select(0, 0);
            }
            this.boir.bnxs.bpb(this.boir.bobo);
        }
    }
}

