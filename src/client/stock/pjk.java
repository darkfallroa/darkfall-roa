// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pjk
implements ActionListener {
    final /* synthetic */ pix cain;

    pjk(pix pix2) {
        this.cain = pix2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.cain.cahq) {
            nwx nwx2 = new nwx();
            switch (this.cain.cahk) {
                case TRAINING: {
                    nwx2.setCurrentDirectory(new lqo(pix.caha + "trainingTemplates"));
                }
            }
            int n = nwx2.showOpenDialog(this.cain.bwhb);
            if (n == 0) {
                this.cain.cahs = nwx2.tfa().getName();
                this.cain.abt(nwx2.tfa());
            }
        }
    }
}

