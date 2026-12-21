// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

class myi
extends MouseAdapter {
    final /* synthetic */ mxv bocb;

    myi(mxv mxv2) {
        this.bocb = mxv2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            if (this.bocb.bobo == "FA_Function") {
                this.bocb.bobo = "";
                this.bocb.bobh.setBackground(this.bocb.bobn);
                this.bocb.bobh.select(0, 0);
            } else {
                this.bocb.bobo = "FA_Function";
                this.bocb.bobh.setBackground(this.bocb.bobm);
                this.bocb.bobh.select(0, 0);
            }
            this.bocb.bnxs.boz(this.bocb.bobo);
        }
    }
}

