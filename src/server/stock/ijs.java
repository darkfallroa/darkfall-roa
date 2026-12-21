// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ijs
implements ActionListener {
    final /* synthetic */ con eIe;

    ijs(con con2) {
        this.eIe = con2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        con.b((con)this.eIe, (ActionEvent)actionEvent);
    }
}

