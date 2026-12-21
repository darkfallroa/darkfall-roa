// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

class jca
implements ActionListener {
    final /* synthetic */ String hJQ;
    final /* synthetic */ JPanel hsp;
    final /* synthetic */ dee juA;

    jca(dee dee2, String string, JPanel jPanel) {
        this.juA = dee2;
        this.hJQ = string;
        this.hsp = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dee.b(this.juA, this.hJQ);
        dee.d(this.juA).remove((Component)this.hsp);
        dee.d(this.juA).revalidate();
    }
}

