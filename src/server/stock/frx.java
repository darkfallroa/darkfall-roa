// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class frx
implements ActionListener {
    final /* synthetic */ JCheckBox gQx;
    final /* synthetic */ jah dB;

    frx(jah jah2, JCheckBox jCheckBox) {
        this.dB = jah2;
        this.gQx = jCheckBox;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jah.a(this.dB, this.gQx.isSelected());
    }
}

