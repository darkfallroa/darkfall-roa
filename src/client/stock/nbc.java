// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class nbc
extends MouseAdapter {
    final /* synthetic */ nay boka;

    nbc(nay nay2) {
        this.boka = nay2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (this.boka.bobo == "AS_Action") {
                this.boka.bobo = "";
                this.boka.bojs.setBackground(this.boka.bobn);
                this.boka.bojs.select(0, 0);
            } else {
                this.boka.bobo = "AS_Action";
                this.boka.bojs.setBackground(this.boka.bobm);
                this.boka.bojs.select(0, 0);
            }
            this.boka.bnxs.boy(this.boka.bobo);
        }
    }
}

