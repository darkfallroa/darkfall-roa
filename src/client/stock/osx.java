// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JList;

class osx
implements ActionListener {
    final /* synthetic */ JList byqg;
    final /* synthetic */ JDialog byqh;
    final /* synthetic */ osn byqi;

    osx(osn osn2, JList jList, JDialog jDialog) {
        this.byqi = osn2;
        this.byqg = jList;
        this.byqh = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byqi.bypu = (String)this.byqg.getSelectedValue();
        this.byqh.dispose();
    }
}

