// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class puy
extends MouseAdapter {
    final /* synthetic */ puw cbpj;

    puy(puw puw2) {
        this.cbpj = puw2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2) {
            try {
                this.cbpj.aaa(this.cbpj.cboz, this.cbpj.cboz.tof(), this.cbpj.cboz.tfa().getName());
            }
            catch (Exception exception) {
                nhv.aav(0, this.getClass().getName(), "Directory");
            }
        }
    }
}

