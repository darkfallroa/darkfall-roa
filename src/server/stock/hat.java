// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.util.SFVector3;

class hat
implements ActionListener {
    final /* synthetic */ ims hQX;

    hat(ims ims2) {
        this.hQX = ims2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (ims.b(this.hQX).isCleanedUp()) {
            return;
        }
        SFVector3 sFVector3 = act.agL;
        sFVector3.subtract(ims.b(this.hQX).getPosition());
        if (ims.b(this.hQX).bAV().getRollOffType() == 0) {
            ims.b(this.hQX).bAV().co(sFVector3.length() / 4.0f);
        } else {
            ims.b(this.hQX).bAV().setMaxRadius(sFVector3.length());
        }
        ims.b(this.hQX).bAT();
        this.hQX.bGu();
    }
}

