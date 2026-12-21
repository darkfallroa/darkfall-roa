// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JTextField;

class gvb
implements ActionListener {
    final /* synthetic */ String hJQ;
    final /* synthetic */ JPanel hJR;
    final /* synthetic */ lif gRy;

    gvb(lif lif2, String string, JPanel jPanel) {
        this.gRy = lif2;
        this.hJQ = string;
        this.hJR = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lif.d(this.gRy).remove(this.hJQ);
        lif.e(this.gRy).remove((Component)this.hJR);
        lif.e(this.gRy).revalidate();
        for (int i2 = 0; i2 < lif.f(this.gRy).size(); ++i2) {
            hir hir2 = (hir)lif.f(this.gRy).get(i2);
            JTextField jTextField = (JTextField)hir2.getFirst();
            String string = jTextField.getText();
            if (!string.toLowerCase().equals(this.hJQ.toLowerCase())) continue;
            lif.f(this.gRy).remove(i2);
            break;
        }
    }
}

