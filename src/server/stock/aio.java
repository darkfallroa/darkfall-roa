// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class aio
implements ActionListener {
    final /* synthetic */ bnt aAT;

    aio(bnt bnt2) {
        this.aAT = bnt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.aAT.cHG.getSelectedIndex() != -1) {
            float f2 = this.aAT.cHG.getSelectedIndex() != 0 ? Float.valueOf((String)this.aAT.cHG.getSelectedItem()).floatValue() : -1.0f;
            bnt.a(this.aAT, f2);
        }
    }
}

