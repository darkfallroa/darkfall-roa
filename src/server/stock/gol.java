// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gol
implements ActionListener {
    final /* synthetic */ con eIe;

    gol(con con2) {
        this.eIe = con2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object[] objectArray;
        if (actionEvent.getActionCommand() == "Remove item" && (objectArray = con.e((con)this.eIe).getSelectedValues()) != null) {
            for (Object object : objectArray) {
                ft ft2 = (ft)object;
                this.eIe.a(ft2);
            }
        }
    }
}

