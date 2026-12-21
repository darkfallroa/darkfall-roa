// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JColorChooser;
import spenefett.util.SFColorRGBA;

class elr
implements ActionListener {
    final /* synthetic */ jah frd;
    final /* synthetic */ atz frf;
    final /* synthetic */ atz fre;

    elr(atz atz2, jah jah2, atz atz3) {
        this.fre = atz2;
        this.frd = jah2;
        this.frf = atz3;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JColorChooser jColorChooser = new JColorChooser();
        Color color = JColorChooser.showDialog(this.frf, "Pick a Color ", this.fre.TY.getColor());
        if (color != null) {
            float f2 = (float)color.getRed() / 255.0f;
            float f3 = (float)color.getGreen() / 255.0f;
            float f4 = (float)color.getBlue() / 255.0f;
            atz.a(this.fre, new SFColorRGBA(f2, f3, f4, this.fre.TY.a));
        }
    }
}

