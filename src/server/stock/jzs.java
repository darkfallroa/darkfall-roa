// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jzs
implements ActionListener {
    final /* synthetic */ String jXf;
    final /* synthetic */ egm eoF;

    jzs(egm egm2, String string) {
        this.eoF = egm2;
        this.jXf = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        egm.b(this.eoF, this.jXf);
    }
}

