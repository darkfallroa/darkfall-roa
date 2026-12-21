// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class owa
implements ActionListener {
    final /* synthetic */ ovg bywu;

    owa(ovg ovg2) {
        this.bywu = ovg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        for (int i = 0; i < this.bywu.bysv.length; ++i) {
            mol mol2 = (mol)this.bywu.bwdk.atj(4100);
            mol2.ahm(this.bywu.bysv[i]);
            this.bywu.bwdk.aaa(mol2, null, null);
        }
    }
}

