// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JTextField;

class gld
implements KeyListener {
    final /* synthetic */ JTextField hsf;
    final /* synthetic */ gdq fWn;

    gld(gdq gdq2, JTextField jTextField) {
        this.fWn = gdq2;
        this.hsf = jTextField;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        String string = this.hsf.getText();
        this.fWn.b(string, this.hsf);
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

