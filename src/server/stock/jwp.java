// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jwp
implements ActionListener {
    final /* synthetic */ foy jTz;

    jwp(foy foy2) {
        this.jTz = foy2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        foy.c(this.jTz, actionEvent);
    }
}

