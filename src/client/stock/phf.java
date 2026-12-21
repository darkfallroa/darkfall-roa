// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class phf
extends KeyAdapter {
    final /* synthetic */ JSlider caco;
    final /* synthetic */ JLabel cacp;
    final /* synthetic */ String cacq;
    final /* synthetic */ pgr cacr;

    phf(pgr pgr2, JSlider jSlider, JLabel jLabel, String string) {
        this.cacr = pgr2;
        this.caco = jSlider;
        this.cacp = jLabel;
        this.cacq = string;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 37 || keyEvent.getKeyCode() == 39) {
            float f = (float)this.caco.getValue() / 10.0f;
            this.cacp.setText(String.valueOf(f));
            dex dex2 = (dex)this.cacr.btct.get(this.cacq);
            dex2.ikd = f;
            this.cacr.aab(this.caco, f);
        }
    }
}

