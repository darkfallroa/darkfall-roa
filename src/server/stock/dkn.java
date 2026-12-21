// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

final class dkn
implements Runnable {
    dkn() {
    }

    @Override
    public void run() {
        new dfw((Frame)new JFrame(), true).setVisible(true);
    }
}

