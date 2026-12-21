// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JColorChooser;
import spenefett.util.SFColorRGBA;

class pbb
implements ActionListener {
    final /* synthetic */ ozk bzin;
    final /* synthetic */ pba bzio;
    final /* synthetic */ pba bzip;

    pbb(pba pba2, ozk ozk2, pba pba3) {
        this.bzip = pba2;
        this.bzin = ozk2;
        this.bzio = pba3;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JColorChooser jColorChooser = new JColorChooser();
        Color color = JColorChooser.showDialog(this.bzio, "Pick a Color ", this.bzip.glo.getColor());
        if (color != null) {
            float f = (float)color.getRed() / 255.0f;
            float f2 = (float)color.getGreen() / 255.0f;
            float f3 = (float)color.getBlue() / 255.0f;
            this.bzip.aah(new SFColorRGBA(f, f2, f3, this.bzip.glo.a));
        }
    }
}

