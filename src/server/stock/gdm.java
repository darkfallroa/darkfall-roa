// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gdm
implements ActionListener {
    final /* synthetic */ ifi hfG;

    gdm(ifi ifi2) {
        this.hfG = ifi2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ifi.a(this.hfG, actionEvent);
    }
}

