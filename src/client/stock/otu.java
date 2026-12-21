// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class otu
implements ActionListener {
    final /* synthetic */ oto byrx;

    otu(oto oto2) {
        this.byrx = oto2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.byrx.byrq.isCleanedUp()) {
            return;
        }
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxf;
        sFVector3.subtract(this.byrx.byrq.getPosition());
        if (this.byrx.byrq.jzf().getRollOffType() == 0) {
            this.byrx.byrq.jzf().ahu(sFVector3.length() / 4.0f);
        } else {
            this.byrx.byrq.jzf().setMaxRadius(sFVector3.length());
        }
        this.byrx.byrq.jzd();
        this.byrx.trl();
    }
}

