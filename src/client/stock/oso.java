// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;

class oso
implements ActionListener {
    final /* synthetic */ oth bypv;
    final /* synthetic */ JTextField bypw;
    final /* synthetic */ osn bypx;

    oso(osn osn2, oth oth2, JTextField jTextField) {
        this.bypx = osn2;
        this.bypv = oth2;
        this.bypw = jTextField;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bypx.trg();
        if (string != null) {
            this.bypv.setTextureName(string);
            this.bypw.setText(string);
            this.bypx.tri();
        }
    }
}

