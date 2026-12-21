// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class jbu
implements ActionListener {
    final /* synthetic */ dee juA;

    jbu(dee dee2) {
        this.juA = dee2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dee.a(this.juA, JOptionPane.showInputDialog(dee.a(this.juA), (Object)"SFFile Name"));
        dee.a(this.juA).rescanCurrentDirectory();
    }
}

