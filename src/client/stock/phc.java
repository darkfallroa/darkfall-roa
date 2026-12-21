// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class phc
implements ActionListener {
    final /* synthetic */ pgr caci;

    phc(pgr pgr2) {
        this.caci = pgr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.caci.cabe.getSelectedIndex() != -1) {
            float f = this.caci.cabe.getSelectedIndex() != 0 ? Float.valueOf((String)this.caci.cabe.getSelectedItem()).floatValue() : -1.0f;
            this.caci.bai(f);
        }
    }
}

