// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class ail
extends KeyAdapter {
    final /* synthetic */ JSlider aAV;
    final /* synthetic */ JLabel aAW;
    final /* synthetic */ String aAS;
    final /* synthetic */ bnt aAT;

    ail(bnt bnt2, JSlider jSlider, JLabel jLabel, String string) {
        this.aAT = bnt2;
        this.aAV = jSlider;
        this.aAW = jLabel;
        this.aAS = string;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 37 || keyEvent.getKeyCode() == 39) {
            float f2 = (float)this.aAV.getValue() / 10.0f;
            this.aAW.setText(String.valueOf(f2));
            fmy fmy2 = (fmy)bnt.d(this.aAT).get(this.aAS);
            fmy2.exq = f2;
            bnt.a(this.aAT, this.aAV, f2);
        }
    }
}

