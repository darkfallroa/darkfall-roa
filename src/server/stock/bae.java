// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class bae
implements ActionListener {
    final /* synthetic */ hdw bsg;

    bae(hdw hdw2) {
        this.bsg = hdw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hdw.a(this.bsg, actionEvent);
    }
}

