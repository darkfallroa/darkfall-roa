// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class phy
implements ActionListener {
    phy(phu phu2) {
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = phu.cafc.getText();
        try {
            int n = Integer.parseInt(string);
            phu.cafb.setValue(n);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

