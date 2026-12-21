// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class fyv
implements Runnable {
    fyv() {
    }

    @Override
    public void run() {
        new ing((Frame)new JFrame(), true).setVisible(true);
    }
}

