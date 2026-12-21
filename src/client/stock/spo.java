// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class spo
implements ActionListener {
    final /* synthetic */ pnk cyud;

    spo(pnk pnk2) {
        this.cyud = pnk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        pia pia2 = new pia(this.cyud.znh);
        pia2.aaa(this.cyud.bwdk);
        this.cyud.bwdk.tdt().add(pia2);
        pia2.setVisible(true);
    }
}

