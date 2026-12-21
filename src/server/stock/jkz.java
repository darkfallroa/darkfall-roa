// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class jkz
implements Runnable {
    jkz() {
    }

    @Override
    public void run() {
        new ry((Frame)new JFrame(), true).setVisible(true);
    }
}

