// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class phe
extends MouseAdapter {
    final /* synthetic */ JSlider cack;
    final /* synthetic */ JLabel cacl;
    final /* synthetic */ String cacm;
    final /* synthetic */ pgr cacn;

    phe(pgr pgr2, JSlider jSlider, JLabel jLabel, String string) {
        this.cacn = pgr2;
        this.cack = jSlider;
        this.cacl = jLabel;
        this.cacm = string;
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        float f = (float)this.cack.getValue() / 10.0f;
        this.cacl.setText(String.valueOf(f));
        dex dex2 = (dex)this.cacn.btct.get(this.cacm);
        dex2.ikd = f;
        this.cacn.aab(this.cack, f);
    }
}

