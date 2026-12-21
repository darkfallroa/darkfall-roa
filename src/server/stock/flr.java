// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.JOptionPane;

class flr
implements ActionListener {
    final /* synthetic */ bbl ggz;

    flr(bbl bbl2) {
        this.ggz = bbl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = ".\\Program Files\\TextPad 4\\TextPad.exe ";
        String string2 = bbl.b(this.ggz).aBK();
        try {
            Runtime.getRuntime().exec(string + string2);
        }
        catch (IOException iOException) {
            JOptionPane.showMessageDialog(bbl.c(this.ggz), "The document doesn't exist!", "Document not found!", 0);
            iOException.printStackTrace();
        }
    }
}

