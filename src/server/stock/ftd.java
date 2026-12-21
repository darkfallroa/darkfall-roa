// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class ftd
implements ActionListener {
    final /* synthetic */ lif gRy;

    ftd(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lif.a(this.gRy, JOptionPane.showInputDialog(lif.b(this.gRy), (Object)"SFFile Name"), "SFSkinningInventory");
    }
}

