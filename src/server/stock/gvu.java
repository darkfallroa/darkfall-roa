// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JTextField;

class gvu
implements ActionListener {
    final /* synthetic */ String hJQ;
    final /* synthetic */ JPanel hKc;
    final /* synthetic */ lif gRy;

    gvu(lif lif2, String string, JPanel jPanel) {
        this.gRy = lif2;
        this.hJQ = string;
        this.hKc = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lif.h(this.gRy).remove(this.hJQ);
        lif.i(this.gRy).remove((Component)this.hKc);
        lif.i(this.gRy).revalidate();
        for (int i2 = 0; i2 < lif.j(this.gRy).size(); ++i2) {
            hir hir2 = (hir)lif.j(this.gRy).get(i2);
            JTextField jTextField = (JTextField)hir2.getFirst();
            String string = jTextField.getText();
            if (!string.toLowerCase().equals(this.hJQ.toLowerCase())) continue;
            lif.j(this.gRy).remove(i2);
            break;
        }
    }
}

