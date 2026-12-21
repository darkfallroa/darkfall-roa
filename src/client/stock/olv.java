// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class olv
implements Runnable {
    olv() {
    }

    @Override
    public void run() {
        new olo((Frame)new JFrame(), true).setVisible(true);
    }
}

