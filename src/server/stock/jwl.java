// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jwl
implements ActionListener {
    final /* synthetic */ foy jTz;

    jwl(foy foy2) {
        this.jTz = foy2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        foy.a(this.jTz, actionEvent);
    }
}

