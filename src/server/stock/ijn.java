// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ijn
implements ActionListener {
    final /* synthetic */ con eIe;

    ijn(con con2) {
        this.eIe = con2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        con.e((con)this.eIe, (ActionEvent)actionEvent);
    }
}

