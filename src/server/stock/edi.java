// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;

class edi
implements ActionListener {
    final /* synthetic */ frt ffK;
    final /* synthetic */ JTextField dZV;
    final /* synthetic */ iav bok;

    edi(iav iav2, frt frt2, JTextField jTextField) {
        this.bok = iav2;
        this.ffK = frt2;
        this.dZV = jTextField;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = iav.a(this.bok);
        if (string != null) {
            this.ffK.setTextureName(string);
            this.dZV.setText(string);
            iav.b(this.bok);
        }
    }
}

