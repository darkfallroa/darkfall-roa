// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class gqu
implements ActionListener {
    final /* synthetic */ bkz abr;

    gqu(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = bkz.f(this.abr);
        if (string != null) {
            JOptionPane.showMessageDialog(this.abr, "Found template [" + string + "] for Animation [" + bkz.c(this.abr).dX() + "]. Auto-mapping and saving files.");
            bkz.a(this.abr, string);
            jxv jxv2 = new jxv();
            jtz jtz2 = new jtz(hip.igT + "xml-files/object/animation/" + bkz.c(this.abr).dX());
            jxv2.a(bkz.c(this.abr), jtz2, true);
        } else {
            JOptionPane.showMessageDialog(this.abr, "Found no valid template for Animation [" + bkz.c(this.abr).dX() + "]. Falling back to simple auto-mapping.");
            bkz.g(this.abr);
        }
    }
}

