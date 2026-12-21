// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class pgv
extends KeyAdapter {
    final /* synthetic */ JSlider cabw;
    final /* synthetic */ JLabel cabx;
    final /* synthetic */ String caby;
    final /* synthetic */ pgr cabz;

    pgv(pgr pgr2, JSlider jSlider, JLabel jLabel, String string) {
        this.cabz = pgr2;
        this.cabw = jSlider;
        this.cabx = jLabel;
        this.caby = string;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 37 || keyEvent.getKeyCode() == 39) {
            float f = this.cabw.getValue();
            this.cabx.setText(String.valueOf(f));
            dex dex2 = (dex)this.cabz.btct.get(this.caby);
            dex2.vkr = f;
            this.cabz.aaa(this.cabw, f);
        }
    }
}

