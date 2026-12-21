// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class ozy
implements ActionListener {
    final /* synthetic */ JCheckBox bzgx;
    final /* synthetic */ ozk bzgy;

    ozy(ozk ozk2, JCheckBox jCheckBox) {
        this.bzgy = ozk2;
        this.bzgx = jCheckBox;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzgy.akvd = this.bzgx.isSelected();
    }
}

