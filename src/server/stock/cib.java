// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class cib
extends MouseAdapter {
    final /* synthetic */ JSlider dFw;
    final /* synthetic */ JLabel dFx;
    final /* synthetic */ String aAS;
    final /* synthetic */ bnt aAT;

    cib(bnt bnt2, JSlider jSlider, JLabel jLabel, String string) {
        this.aAT = bnt2;
        this.dFw = jSlider;
        this.dFx = jLabel;
        this.aAS = string;
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 1 && mouseEvent.getButton() == 1) {
            float f2 = this.dFw.getValue();
            this.dFx.setText(String.valueOf(f2));
            fmy fmy2 = (fmy)bnt.d(this.aAT).get(this.aAS);
            fmy2.ghU = f2;
            bnt.c(this.aAT, this.dFw, f2);
        }
    }
}

