// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jzw
implements ActionListener {
    final /* synthetic */ egm eoF;

    jzw(egm egm2) {
        this.eoF = egm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        krn krn2 = new krn();
        krn2.setCurrentDirectory(new jtz(egm.fkg));
        int n2 = krn2.showOpenDialog(egm.d(this.eoF));
        if (n2 == 0 && krn2.lR() != null) {
            egm.c(this.eoF, krn2.lR());
        }
    }
}

