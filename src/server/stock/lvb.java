// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

class lvb
implements ActionListener {
    final /* synthetic */ JPanel lzf;
    final /* synthetic */ hbz dSn;

    lvb(hbz hbz2, JPanel jPanel) {
        this.dSn = hbz2;
        this.lzf = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hbz.z(this.dSn).remove((Component)this.lzf);
        hbz.z(this.dSn).revalidate();
    }
}

