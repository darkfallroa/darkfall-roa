// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class hfk
implements ActionListener {
    final /* synthetic */ dwn kP;

    hfk(dwn dwn2) {
        this.kP = dwn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dwn.a(this.kP);
    }
}

