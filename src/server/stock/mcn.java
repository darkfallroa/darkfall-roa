// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class mcn
implements ActionListener {
    final /* synthetic */ jyb ejd;

    mcn(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == jyb.c(this.ejd)) {
            jyb.d(this.ejd);
            return;
        }
        if (actionEvent.getSource() == jyb.e(this.ejd)) {
            return;
        }
        if (actionEvent.getSource() == jyb.f(this.ejd)) {
            return;
        }
    }
}

