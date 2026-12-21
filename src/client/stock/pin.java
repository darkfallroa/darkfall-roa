// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import javax.swing.JFrame;

class pin
implements Runnable {
    pin() {
    }

    @Override
    public void run() {
        new pif((Frame)new JFrame(), true).setVisible(true);
    }
}

