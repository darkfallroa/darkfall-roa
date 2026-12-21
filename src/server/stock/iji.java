// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class iji
implements ActionListener {
    final /* synthetic */ con eIe;

    iji(con con2) {
        this.eIe = con2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        con.g((con)this.eIe, (ActionEvent)actionEvent);
    }
}

