// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class cjr
implements ActionListener {
    final /* synthetic */ hhk dGN;

    cjr(hhk hhk2) {
        this.dGN = hhk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = hhk.bpQ().getText();
        try {
            int n2 = Integer.parseInt(string);
            hhk.bpR().setValue(n2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

