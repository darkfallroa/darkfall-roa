// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jwn
implements ActionListener {
    final /* synthetic */ foy jTz;

    jwn(foy foy2) {
        this.jTz = foy2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        foy.b(this.jTz, actionEvent);
    }
}

