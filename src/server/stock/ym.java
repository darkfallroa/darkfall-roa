// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class ym
implements Runnable {
    ym() {
    }

    @Override
    public void run() {
        new cku((Frame)new JFrame(), true).setVisible(true);
    }
}

