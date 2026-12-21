// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JColorChooser;
import spenefett.util.SFColorRGBA;

class mwm
implements ActionListener {
    final /* synthetic */ mwk bnvj;

    mwm(mwk mwk2) {
        this.bnvj = mwk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Color color = JColorChooser.showDialog(this.bnvj, "Choose New Color", this.bnvj.bnve);
        if (color != null) {
            this.bnvj.bnve = color;
            this.bnvj.bnvd = new SFColorRGBA(this.bnvj.bnve);
            this.bnvj.bnvf.setText(this.bnvj.bnvd.toString());
        }
    }
}

