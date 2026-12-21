// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jyt
implements ActionListener {
    final /* synthetic */ jyb ejd;

    jyt(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.ejd.jUq.clear();
        jyb.a(this.ejd);
        if (jyb.b(this.ejd) != null) {
            jyb.b(this.ejd).cwC();
        }
    }
}

