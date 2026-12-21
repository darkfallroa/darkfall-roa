// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import spenefett.util.SFDarkfallConfig;

class ocy
implements ActionListener {
    final /* synthetic */ ocs bwut;

    ocy(ocs ocs2) {
        this.bwut = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bwut.tiu();
        if (string != null) {
            JOptionPane.showMessageDialog(this.bwut, "Found template [" + string + "] for Animation [" + this.bwut.bwsw.gar() + "]. Auto-mapping and saving files.");
            this.bwut.bvt(string);
            lwq lwq2 = new lwq();
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/" + this.bwut.bwsw.gar());
            lwq2.aaa(this.bwut.bwsw, lqo2, true);
        } else {
            JOptionPane.showMessageDialog(this.bwut, "Found no valid template for Animation [" + this.bwut.bwsw.gar() + "]. Falling back to simple auto-mapping.");
            this.bwut.tiv();
        }
    }
}

