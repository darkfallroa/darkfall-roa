// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class jdu
implements Runnable {
    jdu() {
    }

    @Override
    public void run() {
        hmu hmu2 = new hmu((Frame)new JFrame(), true);
        hmu2.addWindowListener(new atj(this));
        hmu2.setVisible(true);
    }
}

