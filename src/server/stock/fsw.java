// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class fsw
implements ActionListener {
    final /* synthetic */ lif gRy;

    fsw(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2;
        String string = lif.b(this.gRy).lR().getName();
        if (lif.b(this.gRy).lR().exists() && (n2 = JOptionPane.showConfirmDialog(lif.b(this.gRy), "Overriding SFFile ? " + lif.b(this.gRy).lR().getName())) == 0 && lif.b(this.gRy).lR() != null) {
            lif.a(this.gRy, string, "SFSkinningInventory");
        }
    }
}

