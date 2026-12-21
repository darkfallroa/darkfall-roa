// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ain
implements ActionListener {
    final /* synthetic */ bnt aAT;

    ain(bnt bnt2) {
        this.aAT = bnt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.aAT.cHK.getSelectedIndex() != -1) {
            int n2 = hsj.bvJ().getType((String)this.aAT.cHK.getSelectedItem());
            bnt.a(this.aAT, n2);
        }
    }
}

