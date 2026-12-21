// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JTextField;

class pje
implements KeyListener {
    final /* synthetic */ JTextField caid;
    final /* synthetic */ pix caie;

    pje(pix pix2, JTextField jTextField) {
        this.caie = pix2;
        this.caid = jTextField;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        String string = this.caid.getText();
        this.caie.aaa(string, this.caid);
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

