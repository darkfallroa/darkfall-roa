// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oau
implements ActionListener {
    final /* synthetic */ oac bwnb;

    oau(oac oac2) {
        this.bwnb = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.bwnb.bwlk) {
            this.bwnb.tgs();
            return;
        }
        if (actionEvent.getSource() == this.bwnb.bwll) {
            return;
        }
        if (actionEvent.getSource() == this.bwnb.bwlm) {
            this.bwnb.tgt();
            return;
        }
    }
}

