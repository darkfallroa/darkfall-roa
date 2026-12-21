// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class phg
extends MouseAdapter {
    final /* synthetic */ JSlider cacs;
    final /* synthetic */ JLabel cact;
    final /* synthetic */ String cacu;
    final /* synthetic */ pgr cacv;

    phg(pgr pgr2, JSlider jSlider, JLabel jLabel, String string) {
        this.cacv = pgr2;
        this.cacs = jSlider;
        this.cact = jLabel;
        this.cacu = string;
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        float f = this.cacs.getValue();
        this.cact.setText(String.valueOf(f));
        dex dex2 = (dex)this.cacv.btct.get(this.cacu);
        dex2.vkq = f;
        this.cacv.aac(this.cacs, f);
    }
}

