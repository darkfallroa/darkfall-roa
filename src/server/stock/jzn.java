// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jzn
implements ActionListener {
    final /* synthetic */ String jXf;
    final /* synthetic */ egm eoF;

    jzn(egm egm2, String string) {
        this.eoF = egm2;
        this.jXf = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        egm.m(this.eoF);
        egm.q(this.eoF).gv(egm.fkg + "/" + this.jXf);
        egm.q(this.eoF).b(new jtz(egm.fkg), new jtz(egm.fkg + "/" + this.jXf));
    }
}

