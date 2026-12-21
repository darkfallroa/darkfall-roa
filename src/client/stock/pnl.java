// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pnl
implements ActionListener {
    final /* synthetic */ pnk catn;

    pnl(pnk pnk2) {
        this.catn = pnk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        pnn pnn2 = new pnn(this.catn);
        pnn2.setLocation(this.catn.bwdk.getX() + 5, this.catn.bwdk.getY() + 5);
        pnn2.setVisible(true);
    }
}

