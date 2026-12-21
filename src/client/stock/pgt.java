// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class pgt
extends KeyAdapter {
    final /* synthetic */ JSlider cabo;
    final /* synthetic */ JLabel cabp;
    final /* synthetic */ String cabq;
    final /* synthetic */ pgr cabr;

    pgt(pgr pgr2, JSlider jSlider, JLabel jLabel, String string) {
        this.cabr = pgr2;
        this.cabo = jSlider;
        this.cabp = jLabel;
        this.cabq = string;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 37 || keyEvent.getKeyCode() == 39) {
            float f = this.cabo.getValue();
            this.cabp.setText(String.valueOf(f));
            dex dex2 = (dex)this.cabr.btct.get(this.cabq);
            dex2.vkq = f;
            this.cabr.aac(this.cabo, f);
        }
    }
}

