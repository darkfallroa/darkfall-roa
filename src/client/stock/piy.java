// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JTextField;

class piy
implements KeyListener {
    final /* synthetic */ JTextField caht;
    final /* synthetic */ pix cahu;

    piy(pix pix2, JTextField jTextField) {
        this.cahu = pix2;
        this.caht = jTextField;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        String string = this.caht.getText();
        this.cahu.aaa(string, this.caht);
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

