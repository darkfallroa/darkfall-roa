// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class cjk
implements ActionListener {
    final /* synthetic */ hhk dGN;

    cjk(hhk hhk2) {
        this.dGN = hhk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = hhk.bpT().getText();
        try {
            int n2 = Integer.parseInt(string);
            hhk.bpS().setValue(n2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

