// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ijp
implements ActionListener {
    final /* synthetic */ con eIe;

    ijp(con con2) {
        this.eIe = con2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        con.d((con)this.eIe, (ActionEvent)actionEvent);
    }
}

