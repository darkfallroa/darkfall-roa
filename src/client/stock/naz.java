// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class naz
extends MouseAdapter {
    final /* synthetic */ nay bojx;

    naz(nay nay2) {
        this.bojx = nay2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (this.bojx.bobo == "ParentSkill") {
                this.bojx.bobo = "";
                this.bojx.bojp.setBackground(this.bojx.bobn);
                this.bojx.bojp.select(0, 0);
            } else {
                this.bojx.bobo = "ParentSkill";
                this.bojx.bojp.setBackground(this.bojx.bobm);
                this.bojx.bojp.select(0, 0);
            }
            this.bojx.bnxs.bpc(this.bojx.bobo);
        }
    }
}

