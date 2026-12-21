// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class chx
extends KeyAdapter {
    final /* synthetic */ JSlider aAQ;
    final /* synthetic */ JLabel aAR;
    final /* synthetic */ String aAS;
    final /* synthetic */ bnt aAT;

    chx(bnt bnt2, JSlider jSlider, JLabel jLabel, String string) {
        this.aAT = bnt2;
        this.aAQ = jSlider;
        this.aAR = jLabel;
        this.aAS = string;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 37 || keyEvent.getKeyCode() == 39) {
            float f2 = this.aAQ.getValue();
            this.aAR.setText(String.valueOf(f2));
            fmy fmy2 = (fmy)bnt.d(this.aAT).get(this.aAS);
            fmy2.ghT = f2;
            bnt.b(this.aAT, this.aAQ, f2);
        }
    }
}

