// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fco
implements ActionListener {
    final /* synthetic */ gdq fWn;

    fco(gdq gdq2) {
        this.fWn = gdq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == gdq.b(this.fWn)) {
            krn krn2 = new krn();
            switch (gdq.c(this.fWn)) {
                case TRAINING: {
                    krn2.setCurrentDirectory(new jtz(gdq.azz + "trainingTemplates"));
                }
            }
            int n2 = krn2.showOpenDialog(gdq.d(this.fWn));
            if (n2 == 0) {
                gdq.a(this.fWn, krn2.lR().getName());
                gdq.a(this.fWn, krn2.lR());
            }
        }
    }
}

