// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class ftf
implements ActionListener {
    final /* synthetic */ lif gRy;

    ftf(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2;
        String string = lif.a(this.gRy).lR().getName();
        if (lif.a(this.gRy).lR().exists() && (n2 = JOptionPane.showConfirmDialog(lif.a(this.gRy), "Overriding SFFile ? " + string)) == 0 && lif.a(this.gRy).lR() != null) {
            lif.a(this.gRy, string, "SFLootInventory");
        }
    }
}

