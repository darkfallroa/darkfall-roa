// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JColorChooser;
import spenefett.util.SFColorRGBA;

class dhz
implements ActionListener {
    final /* synthetic */ ftg ese;

    dhz(ftg ftg2) {
        this.ese = ftg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Color color = JColorChooser.showDialog(this.ese, "Choose New Color", ftg.b(this.ese));
        if (color != null) {
            ftg.a(this.ese, color);
            ftg.a(this.ese, new SFColorRGBA(ftg.b(this.ese)));
            ftg.a(this.ese).setText(ftg.c(this.ese).toString());
        }
    }
}

